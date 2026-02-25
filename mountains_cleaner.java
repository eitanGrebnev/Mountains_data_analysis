import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class mountains_cleaner {

    public static void main(String[] args) 
    {
        Path inputPath = Paths.get("C:\\Users\\eitan\\OneDrive - Lake Washington School District\\School\\running start\\Senior\\Data Structures\\actual_coding_projects\\coding_at_home\\Mountains_project_updated_most\\mountains_db.tsv");

        try {
            BufferedReader br = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8);

            Path cleanPath = Paths.get("C:\\Users\\eitan\\OneDrive - Lake Washington School District\\School\\running start\\Senior\\Data Structures\\actual_coding_projects\\coding_at_home\\Mountains_project_updated_most\\mountains_db_clean.tsv");
            Path dirtyPath = Paths.get("C:\\Users\\eitan\\OneDrive - Lake Washington School District\\School\\running start\\Senior\\Data Structures\\actual_coding_projects\\coding_at_home\\Mountains_project_updated_most\\mountains_db_error.tsv");

            BufferedWriter cleanBw = Files.newBufferedWriter(cleanPath, StandardCharsets.UTF_8);
            BufferedWriter dirtyBw = Files.newBufferedWriter(dirtyPath, StandardCharsets.UTF_8);

            String firstLine = br.readLine();
            dirtyBw.write(firstLine + "\n");
            cleanBw.write(firstLine + "\n");


            while (br.ready()) {
                String line = br.readLine();
                try {
                    String[] parts = line.split("\t");
                    String[] elevation = parts[5].split(" ");
                    if (elevation.length != 2) {
                        throw new Exception ("no meters at end");

                    }
                    Mountains mountain = new Mountains (parts[0], parts[1], parts[2], Double.parseDouble(parts[4]), Double.parseDouble(parts[3]), Double.parseDouble(elevation[0]));

                    if (mountain.isValid()) {
                        cleanBw.write(line + "\n");
                    } else {
                        dirtyBw.write(line + "\n");
                    }

                } catch (Exception e) {
                    dirtyBw.write(line + e.getMessage() + "\n");
                }
            }

            br.close();
            cleanBw.close();
            dirtyBw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
