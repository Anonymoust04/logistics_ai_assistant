package com.example.logistics_ai_assistant;

import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class H2CsvLoader implements ApplicationRunner {

    private final JdbcTemplate jdbc;
    private final Path dataDir;

    // LinkedHashSet is used to maintain insertion order
    private static final Set<String> ENTITIES = new LinkedHashSet<>();

    static{
        ENTITIES.add("country");
        ENTITIES.add("postcode");
        ENTITIES.add("address");
        ENTITIES.add("client");
        ENTITIES.add("hub");
        ENTITIES.add("parcel");
        ENTITIES.add("transport");
        ENTITIES.add("coordinates");
        ENTITIES.add("speed");
        ENTITIES.add("staff"); 
        ENTITIES.add("delivery"); 
        ENTITIES.add("tracking_event");    
    }

    public H2CsvLoader(JdbcTemplate jdbc, @Value("${application.dataset-dir}") Path dataDir) {
        this.jdbc = jdbc;
        this.dataDir = dataDir.toAbsolutePath().normalize();
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("Loading CSV files from " + dataDir);

        for (String entityName: ENTITIES){
            // System.err.println(fileName);
            File csvData = new File(dataDir + "/" + entityName + ".csv");
            CSVParser parser = CSVParser.parse(csvData, null, null);
            parser.iterator().next();
            for (CSVRecord csvRecord : parser) {
                List<String> val = Arrays.stream(csvRecord.values()).map(s -> !"".equals(s) ? "\'" + s + "\'" : null).toList();
                String combinedVal = String.join(",", val);
                String insertCmd = "INSERT INTO " + entityName + " VALUES (" + combinedVal + ");";
                jdbc.execute(insertCmd);
            }
        }
    }
    
}
