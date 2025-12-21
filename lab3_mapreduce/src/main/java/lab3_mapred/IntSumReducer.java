package lab3_mapred;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable; // Importation complète
import org.apache.hadoop.io.Text; // Importation complète
import org.apache.hadoop.mapreduce.Reducer;

public class IntSumReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
    
    private IntWritable result = new IntWritable();

    @Override
    public void reduce (Text key, Iterable<IntWritable> values, Context context)
            throws IOException, InterruptedException {
        
        int sum = 0; // CORRECTION: Initialisation de sum
        
        // Itération et sommation
        for (IntWritable val: values) {
            sum += val.get();
        }
        
        result.set(sum);
        context.write(key, result);
    }
}