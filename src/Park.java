public class Park{
			private String name;
			private double width;
			private double depth;
			private PlotShape park_shape;

			Park(String name,double width,double depth,PlotShape park_shape){
				this.name = name;
				this.width = width;
				this.depth = depth;
				this.park_shape = park_shape;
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

			@Override
			public String toString(){
				return String.format("Name:%s Width:%.02f Depth:%.02f Shape:%s",name,width,depth,park_shape);
			}

}