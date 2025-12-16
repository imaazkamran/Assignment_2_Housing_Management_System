import java.util.Random;
public class Block{
			Random random = new Random();
			private int parking_index;
			private String name;
			Plot plots[][] = new Plot[5][];
			Park parks[] = new Park[2];
			CommercialMarket market_Ablock = new CommercialMarket();
			Block(String name){
				this.name = name;
				//Plot plots[][] = new Plot[5][];
				
				for(int i=0;i<plots.length;i++){
					plots[i] = new Plot[i+5];
				}

				for(int i=0; i<plots.length;i++){
					for(int j=0; j<plots[i].length;j++){
						if(i == 0){
							if(j == 3){
							plots[i][j] = new CornerPlot(i+1,j+1,PlotType.RES_5_MARLA,PlotShape.RECTANGLE,120);
							}
							else{
							plots[i][j] = new Plot(i+1,j+1,PlotType.RES_5_MARLA,PlotShape.RECTANGLE);
							}	
						}
						else if( i == 1){
							if(j == 3){
							plots[i][j] = new CornerPlot(i+1,j+1,PlotType.RES_10_MARLA,PlotShape.RECTANGLE,130);
							}
							else{
							plots[i][j] = new Plot(i+1,j+1,PlotType.RES_10_MARLA,PlotShape.RECTANGLE);	
							}
						}
						else if (i == 2){
							if(j == 3){
							plots[i][j] = new CornerPlot(i+1,j+1,PlotType.RES_1_KANAL,PlotShape.TRAPEZOID,140);
							}
							else{
							plots [i][j] = new Plot(i+1,j+1,PlotType.RES_1_KANAL,PlotShape.TRAPEZOID);
							}
						}
						else if (i == 3){
							plots [i][j] = new Plot(i+1,j+1,PlotType.COMM_SHOP,PlotShape.RECTANGLE);
						}
						else if (i == 4){
							plots [i][j] = new Plot(i+1,j+1,PlotType.COMM_OFFICE,PlotShape.RECTANGLE);
					}
				}

			}

						for(int i=0;i<parks.length;i++){
							parks[i] = new Park("Park "+(i+1),20,30,PlotShape.RECTANGLE);
						}

						parking_index = random.nextInt(5);
						plots[parking_index][3] = new Plot(parking_index,3,PlotType.PARKING,PlotShape.RECTANGLE);
								
					
						

					
						
		}
				
			public void Display(){
						System.out.println("Block:" + name);
						for(int i = 0 ; i<plots.length;i++){
							System.out.println("==============================STREET:" + (i+1)+"==============================");
							for(int j=0;j<plots[i].length;j++){
								System.out.println(plots[i][j]);
							}
						}
						
						System.out.println("==============================Block:" + name + " Parks==============================");
						
						for(int i = 0 ; i<parks.length;i++){
							System.out.println(parks[i]);
						}
						
						System.out.println("==============================Block:" + name + " Commercial Market==============================");
						System.out.println(market_Ablock);
			}

			public String getName(){
				return name;
			}

			public String toString(){
				StringBuilder str = new StringBuilder();
				str.append("------------------------------"+name+"------------------------------");
				str.append("\n");
				for(int i=0;i<plots.length;i++){
					str.append("\n");
					for(int j=0 ; j<plots[i].length;j++){
						str.append(plots[i][j]);
					}
					str.append("\n");
				}
				return str.toString();
			}

			public void bookPlot(String plot_id){
				for(int i=0;i<plots.length;i++){
					for(int j=0;j<plots[i].length;j++){
						if(plots[i][j].getId().equals(plot_id)){
							plots[i][j].bookPlot();
						}
					}
				}
			}

			public void cancelBooking(String plot_id){
				for(int i=0;i<plots.length;i++){
					for(int j=0;j<plots[i].length;j++){
						if(plots[i][j].getId().equals(plot_id)){
							plots[i][j].cancelBooking();
						}
					}
				}
			}

			public int[] totals(){
				int counts[]= new int[2];
				int vacant = 0;
				int occupied = 0;
	
				for(int i=0;i<plots.length;i++){
					for(int j=0 ;j<plots[i].length;j++){
						if(plots[i][j].isAvailable()){
							vacant++;
						}
						else{
							occupied++;
						}
					}
				}
				counts[0] = vacant;
				counts[1] = occupied;
				return counts;
			}

			public int countbyType(PlotType type){
				int count = 0;
				for(int i=0;i<plots.length;i++){
					for(int j=0;j<plots[i].length;j++){	
						if(plots[i][j].getType() == type){
							count++;
						}
					}
				}
				return count;
			}
							


}
		
				
 
				
				
