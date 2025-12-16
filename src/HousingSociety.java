public class HousingSociety{
				private String name;
				Block blocks[];
				private int size=3;

				int free=0;
				int occupied=0;
				
				HousingSociety(String name){
					this.name = name;
					this.blocks = new Block[size];
					this.size = 3;

				blocks[0]=new Block("A Block");
				blocks[1]=new Block("B Block");
				blocks[2]=new Block("C Block");
				
				}

				public void addBlock(Block b){
					if(size == blocks.length){
						Block newblocks[] = new Block[blocks.length*2];
					
					for(int i=0;i<blocks.length;i++){
						newblocks[i]=blocks[i];
					}
					blocks = newblocks;
					
					}

					blocks[size++] = b;
				}

				public Block findBlock(String name){
					for(int i=0;i<blocks.length;i++){
						if(blocks[i].getName().equals(name)){
							return blocks[i];
						}
					}
					return null;
				}

				public String toString(){
					StringBuilder str = new StringBuilder();
					str.append("=============================="+name+"===============================");
					str.append("\n");
					str.append("\n");
					for(int i=0;i<blocks.length;i++){
						str.append(blocks[i]);
					}
					return str.toString();
				}

				public void bookPlot(String plot_id,String block_name){
					for(int i=0;i<blocks.length;i++){
						if(blocks[i].getName().equals(block_name)){
							blocks[i].bookPlot(plot_id);
						}
					}
				}

				public void cancelBooking(String plot_id,String block_name){
					for(int i=0;i<blocks.length;i++){
						if(blocks[i].getName().equals(block_name)){
							blocks[i].cancelBooking(plot_id);
						}
					}
				}

				public int[] totals(){
					int count[] = new int[2];
					int count2[] = new int[2];
					//static int free=0;
					//static int occupied=0;
					for(int i=0;i<blocks.length;i++){
						count = blocks[i].totals();
						free = free + count[0];
						occupied = occupied + count[1];
					}
						count2[0]=free;
						count2[1]=occupied;
					return count2;
				}

				public int totalsbyType(PlotType type){
					int count = 0;
					for(int i=0;i<blocks.length;i++){
						count = count + (blocks[i].countbyType(type));
					}
					return count;
				}

				public String getName(){
					return name;
				}

}			