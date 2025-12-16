public class Shop{
			private String shop_id;
			private String name;
			private double width;
			private double depth;
			private Boolean isAvailable;

			Shop(String name,double width,double depth,int street,int plot){
				this.name = name;
				this.width = width;
				this.depth = depth;
				this.isAvailable = true;
				this.shop_id = String.format("%d-%03d",street,plot);
			}

			public void setName(String name){
				this.name = name;
			}

			public String getName(){
				return name;
			}

			public double getWidth(){
				return width;
			}
		
			public double getDepth(){
				return depth;
			}

			public Boolean isAvailable(){
				return isAvailable;
			}
		
			@Override
			public String toString(){
				return String.format("ID:%s Name:%s Width:%.2f Depth:%.2f Available:%s\n",shop_id,name,width,depth,isAvailable ? "Yes" : "No");
			}

}
			