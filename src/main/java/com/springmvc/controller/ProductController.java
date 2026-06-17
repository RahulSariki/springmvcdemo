package com.springmvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.springmvc.model.Product;
import com.springmvc.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ProductController {
	private ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService=productService;
	}
	
	@GetMapping("/products")
	public ModelAndView getAllProducts() {
		ModelAndView mav=new ModelAndView("product");
		List<Product>productList=productService.getAllProducts();
		mav.addObject("productList",productList);
		return mav;
	}
	
	//@GetMapping("/delete")
	@RequestMapping(method=RequestMethod.GET,value="/delete")
	public ModelAndView deleteProduct(@RequestParam("id") int id) {
		ModelAndView mav=new ModelAndView("product");
		List<Product> productList=productService.getAllProducts();
		mav.addObject("productList",productList);
		boolean isDeleted=productService.deleteProduct(id);
		if(isDeleted) {
			mav.addObject("message","Product Deleted Successfully");
		}
		else {
			mav.addObject("message","Product Deletion failed...Product Not Found");
		}
		return mav;
	}		
		
		@RequestMapping(method=RequestMethod.GET,value="/add")
		public ModelAndView addProduct() {
			ModelAndView mav=new ModelAndView("addProduct");
			mav.addObject("product", new Product());
			return mav;
	}
		 //@PostMapping("/save")
		 //public ModelAndView saveProduct(HttpServletRequest request) {
			// int productId=Integer.parseInt(request.getParameter("productId"));
			// String productName=request.getParameter("productName");
			// ModelAndView mav=new ModelAndView("addProduct");
			// productService.addProduct(product)
			// mav.addObject("product", new Product());
			// return mav;
		// }
		
		@PostMapping("/save")
		 public ModelAndView saveProduct(@ModelAttribute Product product) {
			ModelAndView mav=new ModelAndView("addProduct");
			boolean isAdded=productService.addProduct(product);
			if(isAdded) {
				mav.addObject("msg1","Product Added Successfully");
			}
			else {
				mav.addObject("msg2","Product Already Exists..., Unable to Add Product");
			}
			mav.addObject("product",new Product());
			return mav;
		}

		@RequestMapping(method=RequestMethod.GET,value="/edit")
		public ModelAndView openEditPage(@RequestParam("id") int id) {
		    ModelAndView mav = new ModelAndView("updateProduct");
		    Product product = productService.getProductById(id);
		    mav.addObject("product", product);
		    return mav;
		}

		@PostMapping("/update")
		public ModelAndView updateProduct(@ModelAttribute Product product) {
		    ModelAndView mav = new ModelAndView("updateProduct");
		    boolean isUpdated = productService.updateProduct(product, product.getProductId());
		    if (isUpdated) {
		        mav.addObject("msg1", "Product Updated Successfully");
		    } else {
		        mav.addObject("msg2", "Update Failed");
		    }
		    return mav;
		}


}
