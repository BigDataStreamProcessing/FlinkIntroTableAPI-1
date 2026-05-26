package org.example.flink;

import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

public class HouseStatsApp {

    public static void main(String[] args) throws Exception {

        // =============================================================
        // Inicjalizacja środowiska
        // =============================================================
        StreamExecutionEnvironment env =
                StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnv =
                StreamTableEnvironment.create(env);

        // =============================================================
        // Cel drugi – definicja tabeli źródłowej
        // =============================================================
        // TODO: tableEnv.executeSql("CREATE TABLE house_events ...");

        // =============================================================
        // Cel trzeci – okna
        // =============================================================
        // TODO: Table result = tableEnv.sqlQuery("SELECT ...");

        // =============================================================
        // Cel czwarty – tabela docelowa i uruchomienie
        // =============================================================
        // TODO: tableEnv.executeSql("CREATE TABLE house_stats_sink ...");
        // TODO: tableEnv.executeSql("INSERT INTO house_stats_sink ...");
    }
}