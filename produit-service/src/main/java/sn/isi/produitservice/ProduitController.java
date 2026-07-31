package sn.isi.produitservice;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produits")
public class ProduitController {

	private final ProduitDao produitDao;

	public ProduitController(ProduitDao produitDao) {
		this.produitDao = produitDao;
	}

	@PostMapping
	public Produit ajouter(@RequestBody Produit p) {
		return produitDao.save(p);
	}

	@GetMapping
	public List<Produit> lister() {
		return produitDao.findAll();
	}

}
