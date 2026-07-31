package sn.isi.clientservice;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "produit-service")
public interface ProduitFeign {

	@GetMapping("/produits")
	List<Produit> lister();

}
