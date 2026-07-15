/
interface Letter {
    void writeLetter();
}

interface Resume {
    void createResume();
}


class FormalLetter implements Letter {
    @Override
    public void writeLetter() {
        System.out.println("Writing a Formal Letter: 'Dear Sir/Madam, I am writing to...'");
    }
}

class FormalResume implements Resume {
    @Override
    public void createResume() {
        System.out.println("Creating a Professional Resume with strict margins and Harvard format.");
    }
}


class InformalLetter implements Letter {
    @Override
    public void writeLetter() {
        System.out.println("Writing an Informal Letter: 'Hey friend, what's up? Just wanted to catch up...'");
    }
}

class InformalResume implements Resume {
    @Override
    public void createResume() {
        System.out.println("Creating an Informal/Creative Resume with colorful templates and infographics.");
    }
}


interface DocumentFactory {
    Letter createLetter();
    Resume createResume();
}


class FormalDocumentFactory implements DocumentFactory {
    @Override
    public Letter createLetter() {
        return new FormalLetter();
    }

    @Override
    public Resume createResume() {
        return new FormalResume();
    }
}

class InformalDocumentFactory implements DocumentFactory {
    @Override
    public Letter createLetter() {
        return new InformalLetter();
    }

    @Override
    public Resume createResume() {
        return new InformalResume();
    }
}

// ৬. Client Application
class DocumentGenerator {
    private final Letter letter;
    private final Resume resume;

 
    public DocumentGenerator(DocumentFactory factory) {
        this.letter = factory.createLetter();
        this.resume = factory.createResume();
    }

    public void generateUI() {
        letter.writeLetter();
        resume.createResume();
    }
}


public class DocumentApp {
    public static void main(String[] args) {
        System.out.println("=== Document Generation System ===\n");

      
        System.out.println("--- Client selects: FORMAL MODE ---");
        DocumentFactory formalFactory = new FormalDocumentFactory();
        DocumentGenerator formalApp = new DocumentGenerator(formalFactory);
        formalApp.generateUI();

        System.out.println("\n-----------------------------------------\n");

     
        System.out.println("--- Client selects: INFORMAL MODE ---");
        DocumentFactory informalFactory = new InformalDocumentFactory();
        DocumentGenerator informalApp = new DocumentGenerator(informalFactory);
        informalApp.generateUI();
    }
}
