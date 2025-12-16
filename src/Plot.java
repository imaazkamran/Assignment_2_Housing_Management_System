public class Plot{
			protected String id;
			protected PlotType type;
			protected Boolean isAvailable;
			protected double price;
			protected PlotShape shape;
			protected double area;

			Plot(){
				isAvailable = true;
			}

			Plot(int street,int plot,PlotType type,PlotShape shape){
				id = String.format("%d-%03d",street,plot);
				this.type = type;
				isAvailable = true;
				this.shape = shape;
				price = type.getPrice();
				area = shape.calculateArea(PlotShape.RECTANGLE,10,10);
			}

			public void setType(PlotType type){
				this.type = type;
			}

			public String getId(){
				return id;
			}

			public PlotType getType(){
				return type;
			}

			public Boolean isAvailable(){
				return isAvailable;
			}

			public void bookPlot(){
				if(isAvailable){
					isAvailable = false;
					System.out.println("Plot Booked successfully!");
				}
				else{
					System.out.println("Plot already booked!");
				}
			}

			public void cancelBooking(){
				if(!isAvailable){
					isAvailable = true;
					System.out.println("Booking canceled successfully!");
				}
				else{
					System.out.println("Plot is already available");
				}
			}

			@Override
			public String toString(){
				return String.format("ID:%s Type:%s Available:%s Price:%.0f Shape:%s Area:%.2f\n",id,type,isAvailable ? "Yes" : "No",price,shape,area);
			}

}
				