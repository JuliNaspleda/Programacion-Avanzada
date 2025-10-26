package algoritmos_avidos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class MuroRose {
	private Cañon[] cañones;

	public MuroRose(Cañon[] cañones) {
		this.cañones = cañones;
	}
	
	public List<Cañon> defender(int l, int r){
		List<Cañon> cañones = new LinkedList<>(Arrays.asList(this.cañones));
		cañones.sort(null);
		List<Cañon> ret = new ArrayList<>();
		int pos = 0;
		
		Cañon cañonFueraRango = cañones.getFirst();
		while(cañonFueraRango.getAlcanceDer() < l) {
			cañones.remove(cañonFueraRango);
			cañonFueraRango = cañones.getFirst();
		}
	
		while(pos < r) {
			Cañon defensor = cañones.removeFirst();
			for (Cañon cañon : cañones) {
				if(cañon.getAlcanceDer() > defensor.getAlcanceDer() && cañon.getAlcanceIzq() <= pos) {
					defensor = cañon;
				}
			}
			ret.add(defensor);
			pos = defensor.getAlcanceDer();
		}
		
		return ret;
		
	}
	
}
