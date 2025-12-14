package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: hadoop jar HadoopFileStatus.jar <chemin> <nom_fichier> <nouveau_nom>");
            System.exit(1);
        }

        String dir = args[0];
        String fileName = args[1];
        String newFileName = args[2];

        System.out.println("DIR = " + dir);
System.out.println("FILE = " + fileName);
System.out.println("NEW = " + newFileName);

        Configuration conf = new Configuration();

        try (FileSystem fs = FileSystem.get(conf)) {
            Path filePath = new Path(dir, fileName);
            System.out.println("filePath = " + filePath);


            if (!fs.exists(filePath)) {
                System.out.println("File does not exist: " + filePath);
                System.exit(1);
            }

            FileStatus status = fs.getFileStatus(filePath);

            System.out.println("File Name: " + filePath.getName());
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File owner: " + status.getOwner());
            System.out.println("File permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("File Block Size: " + status.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : blockLocation.getHosts()) {
                    System.out.print(host + " ");
                }
                System.out.println("\n---");
            }

            Path newPath = new Path(dir, newFileName);
            boolean renamed = fs.rename(filePath, newPath);
            System.out.println(renamed ? ("Renamed to: " + newPath) : "Rename failed!");

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
