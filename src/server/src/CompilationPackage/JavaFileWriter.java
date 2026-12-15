    package CompilationPackage;

    import java.io.*;

        public class JavaFileWriter {

            /**
             * Permet d'écrire dans le fichier voulu le code optenu par la compilation des blueprints
             * @param nomFichier
             * @param code
             * @throws IOException
             */
            static public void ecrire(String nomFichier, String code) throws IOException {

                File file = new File(nomFichier);
                // Si le fichier est crée
                if (!file.exists()) {
                    BufferedWriter bw = new BufferedWriter(new FileWriter(file));
                        bw.write("public class " + nomFichier.replace(".java", "") + " {\n");
                        bw.write("    public static void main(String[] args) {\n");
                        bw.write(code + "\n");
                        bw.write("    }\n");
                        bw.write("}\n");
                        bw.close();
                } else {

                    // On récupère le contenu du fichier qui existe déjà
                    StringBuilder contenu = new StringBuilder();
                    String ligne;
                    BufferedReader br = new BufferedReader(new FileReader(file));

                    while ((ligne = br.readLine()) != null) {
                        contenu.append(ligne).append("\n");
                    }
                    br.close();

                    // On enlève ajoute le code avant la dernière accolade ou l'avant dernière dans le main
                    int lastIndex = contenu.lastIndexOf("}");

                    if (nomFichier.equals("Main.java")) {
                        lastIndex = contenu.lastIndexOf("}", lastIndex - 1);
                    }

                    // On remet les accolades retirées
                    contenu = new StringBuilder(contenu.substring(0, lastIndex));
                    if (nomFichier.equals("Main.java")) {
                        contenu.append(code).append("\n}\n}\n");
                    } else {
                        contenu.append(code).append("\n}\n");
                    }

                    BufferedWriter bw = new BufferedWriter(new FileWriter(file));
                    bw.write(contenu.toString());
                    bw.close();
                }
            }
        }
