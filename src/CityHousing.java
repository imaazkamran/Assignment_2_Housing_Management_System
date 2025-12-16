public class CityHousing{
				private String name;
				HousingSociety housingsocieties[];
				private int size;
				
				CityHousing(String name,int size){
					this.name = name;
					this.size = size;

				housingsocieties= new HousingSociety[size];
				
				housingsocieties[0] = new HousingSociety("LDA-1");

			}

			public void addSociety(String name){
				if(size == housingsocieties.length){
					HousingSociety newhousingsocieties[] = new HousingSociety[housingsocieties.length*2];
				
				for(int i=0 ;i<housingsocieties.length;i++){
					newhousingsocieties[i] = housingsocieties[i];
				}
				housingsocieties = newhousingsocieties;
				}
				
				housingsocieties[size++] = new HousingSociety(name);
			}

			public void bookPlot(String city_name,String block_name,String plot_id){
				for(int i=0;i<housingsocieties.length;i++){
					if(housingsocieties[i].getName().equals(city_name)){
						housingsocieties[i].bookPlot(plot_id,block_name);
					}
				}
			}

			public void cancelBooking(String city_name,String block_name,String plot_id){
				for(int i=0;i<housingsocieties.length;i++){
					if(housingsocieties[i].getName().equals(city_name)){
						housingsocieties[i].cancelBooking(plot_id,block_name);
					}
				}
			}

			public String toString(){
				StringBuilder str = new StringBuilder();
				str.append("=============================="+name+"==============================");
				str.append("\n");
				str.append("\n");
				for(int i=0;i<housingsocieties.length;i++){
					str.append(housingsocieties[i]);
				}
				return str.toString();
			}


			


}