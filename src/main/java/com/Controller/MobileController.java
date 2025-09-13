package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Service.MobileService;
import com.entity.MobileEntity;

@RestController
@RequestMapping(value="/mobile/api")

public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postAllvalue")
	public String PostAll(@RequestBody List<MobileEntity> a) {
		return ms.PostAll(a);
	
	}
	@GetMapping(value="/getall") 
	public List<MobileEntity> get() {
		return ms.get();
	}
@GetMapping(value="/id/{a}")
public MobileEntity  getid(@PathVariable Integer a) {
	return ms.getid(a);
}
@PutMapping(value="/update/{a}")
public String getupdate(@RequestBody MobileEntity c,@PathVariable int a) {
	return ms.getupdate(c,a);
}
@DeleteMapping(value="/del/{a}")
public String delet(@PathVariable int a) {
	return ms.delet(a);
}
@PatchMapping(value="/patch/{a}")
public String pat(@RequestBody MobileEntity p,@PathVariable int a) {
	return ms.pat(p,a);
}
@GetMapping(value="/maxi")
public int getmax() {
	return ms.getmax();
}
@GetMapping(value="/maxiobj")
public MobileEntity maxobj() {
	return ms.maxobj();
}
@GetMapping(value="/secmax")
public int sec() {
	return ms.sec();
}
@GetMapping(value="/sum")
public int summing() {
	return ms.summing();
}
@GetMapping(value="/find")
public List<String> findfirst() {
	return ms.findfirst();
}
@GetMapping(value="/secobj")
public MobileEntity obj() {
	return ms.obj();
}
@GetMapping(value="/hik")
public List<MobileEntity> hike() {
	return ms.hike();
}
}
