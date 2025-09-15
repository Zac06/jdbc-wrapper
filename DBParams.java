import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class DBParams {
	private String host;
	private int port;
	private String dbname;
	private String username;
	private String password;
	
	public DBParams(String filename) throws FileNotFoundException, IOException, IllegalPropertyDataException {
		load(filename);
	}

	public DBParams(String host, int port, String dbname, String username, String password) {
		this.host = host;
		this.port = port;
		this.dbname = dbname;
		this.username = username;
		this.password = password;
	}

	public void load(String filename) throws FileNotFoundException, IOException, IllegalPropertyDataException {
		try (BufferedReader fin = new BufferedReader(new FileReader(filename))) {

			String line = "";
			int i = 1;

			while ((line = fin.readLine()) != null) {
				String[] parts = line.split("=", 2);
				if (parts.length != 2) {
					throw new IllegalPropertyDataException("Line " + i
							+ " of the "+filename+" file is not defined correctly. Please define the properties with the following structure: <property name>=<data>. NO EXTRA SPACES");
				}

				switch (parts[0]) {
					case "dbHost": {
						host = parts[1];
						break;
					}
					case "dbPort": {
						try {
							port = Integer.parseInt(parts[1]);
						} catch (NumberFormatException e) {
							throw new IllegalPropertyDataException("Line " + i
									+ " of the "+filename+" file is not defined correctly. Please insert a valid dbPort number.");
						}
						break;
					}
					case "dbName": {
						dbname = parts[1];
						break;
					}
					case "dbUsername": {
						username = parts[1];
						break;
					}
					case "dbPassword": {
						password = parts[1];
						break;
					}
					
					default: {
						/*throw new IllegalPropertyDataException("Line " + i
								+ " of the "+filename+" file is not defined correctly. Please insert a valid property name.");*/
						System.out.println("Unknown property at line "+i+" of the "+filename+" for the DBParams constructor.");
					}
				}

				

				i++;
			}
			if (host == null || dbname == null || username == null || password == null || port <= 0) {
				throw new IllegalPropertyDataException("Missing one or more DB parameters in "+filename+" file, or invalid parameters");
			}
		}
	}

	public String getHost() {
		return host;
	}

	public int getPort() {
		return port;
	}

	public String getDbname() {
		return dbname;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}
	
	

}
