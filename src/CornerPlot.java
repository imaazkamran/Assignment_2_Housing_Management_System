public class CornerPlot extends Plot{
					private double premium = 8.0/100.0;
					private double premium_price;
					private double secondwidth;

					CornerPlot(int street,int plot,PlotType type,PlotShape shape,double secondwidth){
						super(street,plot,type,shape);
						this.secondwidth = secondwidth;
						premium_price = type.getPrice()*premium + type.getPrice();
					}
		
					@Override
					public String toString(){
						//return String.format("%s %.0f",super.toString(),secondwidth);
						return String.format("ID:%s Type:%s Available:%s Price:%.0f Shape:%s Area:%.2f\n",id,type,isAvailable ? "Yes" : "No",premium_price,shape,area);
					}

} 	