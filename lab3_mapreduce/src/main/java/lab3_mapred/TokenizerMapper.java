package lab3_mapred;

import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class TokenizerMapper extends Mapper<Object, Text, Text, IntWritable>{
    
    // CORRECTION: Assurer la présence du signe '=' et utiliser IntWritable(1)
    private final static IntWritable one = new IntWritable(1);
    private Text word = new Text(); // CORRECTION: Assurer la présence du signe '='

    @Override
    public void map (Object key, Text value, Context context) throws
            IOException, InterruptedException {
        
        StringTokenizer itr = new StringTokenizer (value.toString());
        
        while (itr.hasMoreTokens()) {
            // CORRECTION: Déplacement des deux lignes à l'intérieur de la boucle
            word.set(itr.nextToken());
            context.write(word, one);
        }
    }
}