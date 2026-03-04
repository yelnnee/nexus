package fr.nexus.erp;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SaveMode;
import org.apache.spark.sql.SparkSession;

import java.util.Properties;

public class DataEngine {

    public static void runPipeline() {

        System.setProperty("hadoop.home.dir", "C:\\Hadoop\\hadoop-3.3.6");
        System.load("C:\\Hadoop\\hadoop-3.3.6\\bin\\hadoop.dll");

        SparkSession spark = SparkSession.builder()
                .appName("NexusERP")
                .config("spark.master", "local[*]")
                .getOrCreate();

        String url = "jdbc:mysql://localhost:3306/nexus_erp?serverTimezone=UTC";

        Properties props = new Properties();
        props.setProperty("user", "root");
        props.setProperty("password", "");
        props.setProperty("driver", "com.mysql.cj.jdbc.Driver");

        Dataset<Row> df = spark.read().jdbc(url, "server_logs", props);

        // Debug pour vérifier que Spark lit bien MySQL
        df.show();
        df.printSchema();

        Dataset<Row> cleaned = df
                .select("server_name", "region", "status")
                .filter("region IS NOT NULL")
                .orderBy("region", "server_name");

        cleaned.write()
                .mode(SaveMode.Overwrite)
                .partitionBy("region")
                .json("archives_logs_serveurs");

        spark.stop();
    }
}
