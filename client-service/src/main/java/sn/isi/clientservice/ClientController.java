package sn.isi.clientservice;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clients")
public class ClientController {

	private final ClientDao clientDao;
	private final ProduitFeign produitFeign;

	public ClientController(ClientDao clientDao, ProduitFeign produitFeign) {
		this.clientDao = clientDao;
		this.produitFeign = produitFeign;
	}

	@PostMapping
	public Client ajouter(@RequestBody Client c) {
		return clientDao.save(c);
	}

	@GetMapping
	public List<Client> lister() {
		return clientDao.findAll();
	}

	@GetMapping("/produits")
	public List<Produit> listerProduits() {
		return produitFeign.lister();
	}

}
