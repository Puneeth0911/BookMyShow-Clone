package com.alpha.adminService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alpha.adminService.dto.MovieDto;
import com.alpha.adminService.dto.UpdateTheaterDto;
import com.alpha.adminService.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;

	@PutMapping("/movie/update")
//	http://localhost:8083/admin/movie/update
//	{"id":2000,"title":"Avengers Endgame","description":"The Avengers fight to save the universe.","moviecast":"Robert Downey Jr, Chris Evans, Chris Hemsworth","duration":181,"languages":"English"}
	public ResponseEntity<Object> updateMovie(@RequestBody @Valid MovieDto dto) {
		return adminService.updateMovie(dto);
	}

	@GetMapping("/movie/search")
//	http://localhost:8083/admin/movie/search?name=Avengers
	public List<MovieDto> searchMovies(@RequestParam String name) {
		return adminService.searchMovies(name);
	}

	@PatchMapping("/theater/updateAccount")
//	http://localhost:8083/admin/theater/updateAccount?theaterid=252
//	{"name":"INOX Megaplex","description":"Luxury Multiplex Theater","city":"Bangalore","contactno":9988776655,"mailid":"inoxmegaplex@gmail.com"}
	public ResponseEntity<Object> updateTheaterAccount(@RequestParam long theaterid,
			@RequestBody @Valid UpdateTheaterDto dto) {
		return adminService.updateTheaterAccount(theaterid, dto);
	}

	@DeleteMapping("/theater/show/delete")
//	http://localhost:8083/admin/theater/show/delete?theaterid=152&showid=5
	public ResponseEntity<Object> deleteShow(@RequestParam long theaterid, @RequestParam long showid) {
		return adminService.deleteShow(theaterid, showid);
	}
}
