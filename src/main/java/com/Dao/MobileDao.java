package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Repository.mobileRepository;
import com.entity.MobileEntity;

@Repository
public class MobileDao {
@Autowired
mobileRepository mr;
public String postAll(List<MobileEntity> a) {
	mr.saveAll(a);
	return "Saved Successfully";
}
public List<MobileEntity> get() {
	// TODO Auto-generated method stub
	return mr.findAll();
}
public MobileEntity getid(Integer a) {
	// TODO Auto-generated method stub
	return mr.findById(a).orElse(null);
}
public String getupdate(MobileEntity c, int a) {
	// TODO Auto-generated method 
MobileEntity m=mr.findById(a).get(); 
m.setBrand(c.getBrand());
m.setPrice(c.getPrice());
m.setColor(c.getColor());
m.setWarrenty(c.getWarrenty());

	 mr.save(m);
	 return "update Successfully";
}

public String detet(int a) {
	// TODO Auto-generated method stub
	 mr.deleteById(a);
	 return "delete Successfully";
}
public String pat(MobileEntity p, int a) {
	// TODO Auto-generated method stub
	MobileEntity pa=mr.findById(a).get();
	pa.setColor(p.getColor());
	mr.save(pa);
	return "Patch Successful";
}
}
