package com.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dao.MobileDao;
import com.entity.MobileEntity;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String PostAll(List<MobileEntity> a) {
		return md.postAll(a);
		
	}
	public List<MobileEntity> get() {
		// TODO Auto-generated method stub
		return md.get();
	}
	public MobileEntity getid(Integer a) {
		// TODO Auto-generated method stub
		return md.getid(a);
	}
	public String getupdate(MobileEntity c, int a) {
		// TODO Auto-generated method stub
		return md.getupdate(c,a);
	}
	public String delet(int a) {
		// TODO Auto-generated method stub
		return md.detet(a);
	}
	public String pat(MobileEntity p, int a) {
		// TODO Auto-generated method stub
		return md.pat(p,a);
	}
	public int getmax() {
		// TODO Auto-generated method stub
		List<MobileEntity> ma=md.get();
		return ma.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
	}
	public MobileEntity maxobj() {
		// TODO Auto-generated method stub
		List<MobileEntity> a=md.get();
		return a.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}
	public int sec() {
		// TODO Auto-generated method stub
		List<MobileEntity> m=md.get();
		return m.stream().map(x->x.getPrice()).sorted(Comparator.reverseOrder()).skip(1).limit(1).findFirst().get();
	}
	public int summing() {
		// TODO Auto-generated method stub
		List<MobileEntity> m=md.get();
		return m.stream().collect(Collectors.summingInt(x->x.getPrice()));
	}
	public List<String> findfirst() {
		List<MobileEntity> m=md.get();
		return m.stream().map(x->x.getBrand()).filter(x->x.length()<=4).collect(Collectors.toList());
	}
	public MobileEntity obj() {
		List<MobileEntity> m=md.get();
		return m.stream().sorted(Comparator.comparing(MobileEntity::getPrice).reversed()).skip(1).limit(1).findFirst().get();
	}
	public List<MobileEntity> hike() {
		List<MobileEntity> m=md.get();
		return m.stream().filter(x->x.getPrice()>10000).peek(x->x.setPrice(x.getPrice()+x.getPrice()*10/100)).collect(Collectors.toList());
	}
	
	
}
