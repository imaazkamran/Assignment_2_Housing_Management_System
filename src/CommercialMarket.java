public class CommercialMarket{
			Shop market[] = new Shop[12];

			CommercialMarket(){
				int j=1;
			for(int i=0;i<market.length;i++){
				market[i] = new Shop("Shop "+(i+1) , 1 ,2,i+1,j);
				j++;
				}
			}

			public void DisplayMarket(){
				for(int i =0; i<market.length;i++){
				System.out.println(market[i]);
				}
			}

			@Override
			public String toString(){
				StringBuilder str = new StringBuilder();
				for(Shop s : market){
					str.append(s);
				}
				
			return str.toString();
			}
}