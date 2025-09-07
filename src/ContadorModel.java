import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.time.LocalDate;

public class ContadorModel {
    private int contador;
    private int mortesHoje;
    private final File arquivo = new File("contador.xml");

    public ContadorModel() {
        carregar();
    }

    public int getContador() {
        return contador;
    }

    public int getMortesHoje() {
        return mortesHoje;
    }
    public void incrementar() {
        contador++;
        mortesHoje++;
        salvar(); // Indica que foi um incremento
    }

    public void resetar() {
        contador = 0;
        salvar(); // Indica que não foi um incremento (reset)
    }

    private void carregar() {
        if (!arquivo.exists()) {
            this.contador = 0;
            this.mortesHoje = 0;
            return;
        }
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(arquivo);
            doc.getDocumentElement().normalize();

            // Carrega o contador geral
            NodeList listaTotal = doc.getElementsByTagName("mortes");
            if (listaTotal.getLength() > 0) {
                this.contador = Integer.parseInt(listaTotal.item(0).getTextContent());
            } else {
                this.contador = 0;
            }

            // Carrega o contador do dia a partir do histórico
            this.mortesHoje = 0; // Zera por padrão
            NodeList listaHistorico = doc.getElementsByTagName("historico");
            if (listaHistorico.getLength() > 0) {
                Element historicoElem = (Element) listaHistorico.item(0);
                String hoje = LocalDate.now().toString();
                NodeList dias = historicoElem.getElementsByTagName("dia");
                for (int i = 0; i < dias.getLength(); i++) {
                    Element dia = (Element) dias.item(i);
                    if (dia.getAttribute("data").equals(hoje)) {
                        this.mortesHoje = Integer.parseInt(dia.getTextContent());
                        break;
                    }
                }
            }
        } catch (Exception e) {
            this.contador = 0;
            this.mortesHoje = 0;
            e.printStackTrace();
        }
    }

    private void salvar() {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc;
            Element root;

            if (arquivo.exists()) {
                doc = db.parse(arquivo);
                root = doc.getDocumentElement();
            } else {
                doc = db.newDocument();
                root = doc.createElement("dados");
                doc.appendChild(root);
            }

            // Atualiza o valor total de mortes
            NodeList listaContador = root.getElementsByTagName("mortes");
            Element mortesElem;
            if (listaContador.getLength() > 0) {
                mortesElem = (Element) listaContador.item(0);
            } else {
                mortesElem = doc.createElement("mortes");
                root.appendChild(mortesElem);
            }
            mortesElem.setTextContent(Integer.toString(this.contador));

            // Atualiza o histórico
            NodeList listaHistorico = root.getElementsByTagName("historico");
            Element historicoElem;
            if (listaHistorico.getLength() > 0) {
                historicoElem = (Element) listaHistorico.item(0);
            } else {
                historicoElem = doc.createElement("historico");
                root.appendChild(historicoElem);
            }

            String hojeStr = LocalDate.now().toString();
            NodeList dias = historicoElem.getElementsByTagName("dia");
            Element diaHoje = null;
            for (int i = 0; i < dias.getLength(); i++) {
                Element dia = (Element) dias.item(i);
                if (dia.getAttribute("data").equals(hojeStr)) {
                    diaHoje = dia;
                    break;
                }
            }

            if (diaHoje == null) {
                diaHoje = doc.createElement("dia");
                diaHoje.setAttribute("data", hojeStr);
                historicoElem.appendChild(diaHoje);
            }
            // Define o valor do dia com base na variável de instância
            diaHoje.setTextContent(Integer.toString(this.mortesHoje));


            // Salva as alterações no arquivo XML
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer t = tf.newTransformer();
            t.setOutputProperty(OutputKeys.INDENT, "yes");
            t.transform(new DOMSource(doc), new StreamResult(arquivo));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}