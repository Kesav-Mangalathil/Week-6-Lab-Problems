
class Box {
    public void pack() {
        System.out.println("Box is being packed.");
    }

    public void unpack() {
        System.out.println("Box is being unpacked.");
    }
}

class GiftBox extends Box {
    @Override
    public void pack() {
        super.pack();
        System.out.println("Gift wrapping added with ribbon.");
    }

    @Override
    public void unpack() {
        super.unpack();
        System.out.println("Gift wrap removed carefully.");
    }
}

public class GiftBoxDemo {
    public static void main(String[] args) {
        GiftBox g = new GiftBox();
        g.pack();
        g.unpack();
    }
}

