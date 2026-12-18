package com.example.asset.controller;
import com.example.asset.model.Asset;
import com.example.asset.model.AssetStatus;
import com.example.asset.repo.AssetRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.Instant;
@RestController @RequestMapping("/api/assets")
public class AssetController {
 private final AssetRepository assets;
 public AssetController(AssetRepository a){assets=a;}
 public record AssetDto(@NotBlank String assetName,@NotBlank String assetType,AssetStatus status){}
 @GetMapping public java.util.List<Asset> list(){return assets.findAll();}
 @PostMapping public Asset create(@RequestBody AssetDto d){Asset a=new Asset();a.setAssetName(d.assetName().trim());a.setAssetType(d.assetType().trim());a.setStatus(d.status()==null?AssetStatus.AVAILABLE:d.status());return assets.save(a);}
 @PutMapping("/{id}") public Asset update(@PathVariable String id,@RequestBody AssetDto d){
  Asset a=assets.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Asset not found"));
  if(a.getStatus()==AssetStatus.ASSIGNED && d.status()!=AssetStatus.ASSIGNED) throw new ResponseStatusException(HttpStatus.CONFLICT,"Assigned asset must be returned through its assignment first");
  a.setAssetName(d.assetName().trim());a.setAssetType(d.assetType().trim());a.setStatus(d.status());a.setUpdatedAt(Instant.now());return assets.save(a);
 }
}
