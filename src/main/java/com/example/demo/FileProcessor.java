 try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
 String line;
 while ((line = reader.read()) != null) {
 if (line == null) break;
 System.out.println(line);
 } catch (IOException e) {
 if (e instanceof IOException) {
 throw new IOException("Failed to read file", e);
 }
