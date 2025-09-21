interface Dombra {
    void play();
}
interface Sazsyrnai {
    void play();
}
class SimpleDombra implements Dombra {
    @Override
    public void play() {
        System.out.println("Playing the traditional Dombra ");
    }
}
class SimpleSazsyrnai implements Sazsyrnai {
    @Override
    public void play() {
        System.out.println("Playing the traditional Sazsyrnai ");
    }
}
class ElectricDombra implements Dombra {
    @Override
    public void play() {
        System.out.println("Playing the Electric Dombra ");
    }
}
class DigitalSazsyrnai implements Sazsyrnai {
    @Override
    public void play() {
        System.out.println("Playing the Digital Sazsyrnai ");
    }
}
interface InstrumentFactory {
    Dombra createDombra();
    Sazsyrnai createSazsyrnai();
}
class TraditionalInstrumentFactory implements InstrumentFactory {
    @Override
    public Dombra createDombra() {
        return new SimpleDombra();
    }
    @Override
    public Sazsyrnai createSazsyrnai() {
        return new SimpleSazsyrnai();
    }
}
class ModernInstrumentFactory implements InstrumentFactory {
    @Override
    public Dombra createDombra() {
        return new ElectricDombra();
    }
    @Override
    public Sazsyrnai createSazsyrnai() {
        return new DigitalSazsyrnai();
    }
}
public class MusicSchool {
    private final InstrumentFactory factory;
    public MusicSchool(InstrumentFactory factory) {
        this.factory = factory;
    }
    public void concert() {
        Dombra dombra = factory.createDombra();
        Sazsyrnai sazsyrnai = factory.createSazsyrnai();
        dombra.play();
        sazsyrnai.play();
    }
}
