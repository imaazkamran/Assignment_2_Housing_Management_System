public enum PlotShape{
			RECTANGLE,TRAPEZOID,LSHAPE;
		
			private double area;
			
			public double calculateArea(PlotShape shape,double width,double depth){
				if(shape == RECTANGLE){
					area = width*depth;
				}
				else if(shape == TRAPEZOID){
					area = ((width+width/2)*depth);
				}
				else if(shape == LSHAPE){
					area = (width*depth)+(width*depth);
				}
				return area;

			}
}