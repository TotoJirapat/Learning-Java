package toto;

public class CakeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cake c = new Cake("vanilla");
		c.bake();
		c.putTopping("strawberry");
		//วันเกิด
		BirthdayCake bc = new BirthdayCake("chocolate");
		bc.bake();
		bc.putCandleonCake(5);
		//งานแต่ง
		WeddingCake wc = new WeddingCake("strawberry");
		wc.putTopping("chocolate");
		wc.makeCakelayer(10);
		//คัพเค้ก
		CupCake cc = new CupCake("vanilla");
		cc.bake();
		cc.putTopping("Unicorn");

	}

}
