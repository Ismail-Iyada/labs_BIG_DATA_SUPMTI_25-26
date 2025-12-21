package lab3_mapred;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WordCount {
    
    public static void main(String[] args) throws Exception {
        
        if (args.length != 2) {
            System.err.println("Usage: WordCount <input path> <output path>");
            System.exit(-1);
        }

        Configuration conf = new Configuration();
        
        // CORRECTION: Ajout du signe '=' manquant dans l'initialisation du Job [cite: 144]
        Job job = Job.getInstance(conf, "word count");
        
        // Définir les classes
        job.setJarByClass(WordCount.class);
        job.setMapperClass(TokenizerMapper.class); // [cite: 147]
        job.setCombinerClass(IntSumReducer.class); // [cite: 148]
        job.setReducerClass(IntSumReducer.class); // [cite: 148]
        
        // Types de sortie
        job.setOutputKeyClass(Text.class); // [cite: 149]
        job.setOutputValueClass(IntWritable.class); // [cite: 150]
        
        // Chemins d'entrée et de sortie
        FileInputFormat.addInputPath(job, new Path(args[0])); // [cite: 152]
        FileOutputFormat.setOutputPath(job, new Path(args[1])); // [cite: 154]

        // Lancement du Job
        System.exit(job.waitForCompletion(true) ? 0:1); // [cite: 154]
    }
}