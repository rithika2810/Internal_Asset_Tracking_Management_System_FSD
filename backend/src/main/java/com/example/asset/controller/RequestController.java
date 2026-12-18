package com.example.asset.controller;
import com.example.asset.model.*;
import com.example.asset.repo.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.security.Principal;
import java.time.Instant;
@RestController @RequestMapping("/api/requests")
public class RequestController {
 private final AssetRequestRepository requests; private final AssetRepository assets; private final UserRepository users;
 public RequestController(AssetRequestRepository r,AssetRepository a,UserRepository u){requests=r;assets=a;users=u;}
 public record RequestDto(String assetId){}
 @PostMapping public AssetRequest request(@RequestBody RequestDto d,Principal p){
  AppUser user=users.findById(p.getName()).orElseThrow();
  Asset asset=assets.findById(d.assetId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Asset not found"));
  if(asset.getStatus()!=AssetStatus.AVAILABLE) throw new ResponseStatusException(HttpStatus.CONFLICT,"Asset is not available");
  if(requests.existsByAssetIdAndStatus(asset.getId(),RequestStatus.ASSIGNED)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Asset has an active assignment");
  AssetRequest r=new AssetRequest();r.setAssetId(asset.getId());r.setAssetName(asset.getAssetName());r.setRequestedBy(user.getId());r.setRequestedByName(user.getName());r.setStatus(RequestStatus.PENDING);return requests.save(r);
 }
 @GetMapping("/my") public java.util.List<AssetRequest> mine(Principal p){return requests.findByRequestedByOrderByCreatedAtDesc(p.getName());}
 @GetMapping public java.util.List<AssetRequest> all(){return requests.findAllByOrderByCreatedAtDesc();}
 @PostMapping("/{id}/assign") public AssetRequest assign(@PathVariable String id,Principal p){
  AssetRequest r=find(id);Asset a=asset(r);
  if(r.getStatus()!=RequestStatus.PENDING) throw new ResponseStatusException(HttpStatus.CONFLICT,"Only pending requests can be assigned");
  if(a.getStatus()!=AssetStatus.AVAILABLE || requests.existsByAssetIdAndStatus(a.getId(),RequestStatus.ASSIGNED))
   throw new ResponseStatusException(HttpStatus.CONFLICT,"Asset is currently assigned; it must be returned before reassignment");
  a.setStatus(AssetStatus.ASSIGNED);a.setUpdatedAt(Instant.now());assets.save(a);
  r.setStatus(RequestStatus.ASSIGNED);r.setAdminId(p.getName());r.setAssignedAt(Instant.now());r.setUpdatedAt(Instant.now());return requests.save(r);
 }
 @PostMapping("/{id}/return") public AssetRequest returnAsset(@PathVariable String id,Principal p){
  AssetRequest r=find(id);
  if(r.getStatus()!=RequestStatus.ASSIGNED) throw new ResponseStatusException(HttpStatus.CONFLICT,"Request is not an active assignment");
  if(!r.getRequestedBy().equals(p.getName()) && !users.findById(p.getName()).map(u->u.getRole()==Role.ADMIN).orElse(false))
   throw new ResponseStatusException(HttpStatus.FORBIDDEN,"You cannot return another user's asset");
  Asset a=asset(r);a.setStatus(AssetStatus.AVAILABLE);a.setUpdatedAt(Instant.now());assets.save(a);
  r.setStatus(RequestStatus.RETURNED);r.setReturnedAt(Instant.now());r.setUpdatedAt(Instant.now());return requests.save(r);
 }
 @PostMapping("/{id}/reject") public AssetRequest reject(@PathVariable String id){AssetRequest r=find(id);if(r.getStatus()!=RequestStatus.PENDING)throw new ResponseStatusException(HttpStatus.CONFLICT,"Only pending requests can be rejected");r.setStatus(RequestStatus.REJECTED);r.setUpdatedAt(Instant.now());return requests.save(r);}
 private AssetRequest find(String id){return requests.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Request not found"));}
 private Asset asset(AssetRequest r){return assets.findById(r.getAssetId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Asset not found"));}
}
