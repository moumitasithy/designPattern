
interface DocumentProcessor {
    void loadDocument();
    void saveDocument();
}


class DocxProcessor implements DocumentProcessor {
    @Override
    public void loadDocument() {
        System.out.println("DOCX document loaded successfully.");
    }
    
    @Override
    public void saveDocument() {
        System.out.println("DOCX document saved successfully.");
    }
}

class TxtProcessor implements DocumentProcessor {
    @Override
    public void loadDocument() {
        System.out.println("TXT document loaded successfully.");
    }
    
    @Override
    public void saveDocument() {
        System.out.println("TXT document saved successfully.");
    }
}

class PdfProcessor implements DocumentProcessor {
    @Override
    public void loadDocument() {
        System.out.println("PDF document loaded successfully.");
    }
    
    @Override
    public void saveDocument() {
        System.out.println("PDF document saved successfully.");
    }
}

// 3. The Factory Class
class DocumentFactory {
    
    
    public static DocumentProcessor getDocument(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            throw new IllegalArgumentException("Invalid file name!");
        }

       String[] parts = fileName.split("\\.");
        String extension = parts[parts.length - 1].toLowerCase();
       
        if (extension.equals("docx")) {
            return new DocxProcessor();
        } else if (extension.equals("pdf")) {
            return new PdfProcessor();
        } else if (extension.equals("txt")) {
            return new TxtProcessor();
        }

       
        throw new IllegalArgumentException("Unsupported file format: ." + extension);
    }
}


public class DocumentEditorApp {
    public static void main(String[] args) {
        System.out.println("--- Document Processor Testing --- \n");

        try {
         
            String file1 = "resume.docx";
            DocumentProcessor doc1 = DocumentFactory.getDocument(file1);
            doc1.loadDocument();
            doc1.saveDocument();
            
            System.out.println("----------------------------------");

           
            String file2 = "invoice.pdf";
            DocumentProcessor doc2 = DocumentFactory.getDocument(file2);
            doc2.loadDocument();
            doc2.saveDocument();

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}