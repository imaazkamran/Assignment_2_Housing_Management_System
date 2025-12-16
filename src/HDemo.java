public class HDemo{
			public static void main(String args[]){

			/*HousingSociety LDA = new HousingSociety("LDA-1",3);
			System.out.print(LDA);
			Block b1 = new Block("Block D");
			Block b2 = new Block("Block E");
			Block b3 = new Block("Block F");
			LDA.addBlock(b1);
			LDA.addBlock(b2);
			LDA.addBlock(b3);
			System.out.print(LDA);
			Block b = LDA.findBlock("A Block");
			System.out.println(b);
			LDA.bookPlot("1-001","A Block");
			System.out.print(LDA);
			LDA.cancelBooking("1-001","A Block");
			System.out.print(LDA);
			int totals[] = new int[2];
			totals = LDA.totals();
			System.out.println(totals[0]);
			System.out.println(totals[1]);
			System.out.println(LDA.totalsbyType(PlotType.RES_10_MARLA));*/

			CityHousing Lahore = new CityHousing("Lahore",1);
			System.out.println(Lahore);
			Lahore.bookPlot("LDA-1","A Block","1-001");
			}
}