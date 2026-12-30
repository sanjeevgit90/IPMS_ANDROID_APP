package com.aurionpro.gsg_ipms.ui.googlepages;

/*public class MapsActivity extends FragmentActivity implements OnMapReadyCallback, ValueEventListener {

    private static final String TAG ="MapsActivity" ;
    private GoogleMap mMap;
private  PlacesClient placesClient;
    FindCurrentPlaceRequest request;
    DatabaseReference databaseLocation;
    CameraPosition cameraPosition;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);
        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        String apiKey = getString(R.string.places_api_key);
        if (apiKey.equals("")) {
            Toast.makeText(this, "Api Key Error", Toast.LENGTH_LONG).show();
            return;
        }
        databaseLocation = FirebaseDatabase.getInstance().getReference("locationdata");
        databaseLocation.addValueEventListener(this);

        // Setup Places Client
        *//*if (!Places.isInitialized()) {
            Places.initialize(getApplicationContext(), apiKey);
        }

       // Create a new Places client instance. saple
         placesClient = Places.createClient(this);
        List<Place.Field> placeFields = Collections.singletonList(Place.Field.TYPES);
        // Specify the fields to return.
        List<Place.Field> placeFields1 = Arrays.asList(Place.Field.ID, Place.Field.NAME);

*//*
       *//* placesClient.findAutocompletePredictions(request).addOnSuccessListener((response) -> {
            for (AutocompletePrediction prediction : response.getAutocompletePredictions()) {
                Log.i(TAG, prediction.getPlaceId());
                Log.i(TAG, prediction.getPrimaryText(null).toString());
            }
        }).addOnFailureListener((exception) -> {
            if (exception instanceof ApiException) {
                ApiException apiException = (ApiException) exception;
                Log.e(TAG, "Place not found: " + apiException.getStatusCode());
            }
        });*//*

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);


    }
    private String getUrl(double latitide, double longitude, String nearbyPlace)
    {
        StringBuilder googleURL = new StringBuilder("https://maps.googleapis.com/maps/api/place/nearbysearch/json?");
        googleURL.append("location=" + Constant.sLatitude+ "," + Constant.sLongitude);
        googleURL.append("&radius=" + 1000);
        googleURL.append("&type=" + nearbyPlace);
        googleURL.append("&sensor=true");
        googleURL.append("&key=" + getString(R.string.places_api_key));

        Log.d("GoogleMapsActivity", "url = " + googleURL.toString());

        return googleURL.toString();
    }
    public void getHospital(){
        String hospital = "hospital", school = "school", restaurant = "restaurant";
        Object transferData[] = new Object[2];
        GetNearbyPlaces getNearbyPlaces = new GetNearbyPlaces();

        String url = getUrl(0, 0, hospital);
        // transferData[0] = mMap;
        transferData[1] = url;

        getNearbyPlaces.execute(transferData);
        Toast.makeText(this, "Searching for Nearby Hospitals...", Toast.LENGTH_SHORT).show();
        Toast.makeText(this, "Showing Nearby Hospitals...", Toast.LENGTH_SHORT).show();
    }

    *//**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     *//*
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Add a marker in Sydney and move the camera

        LatLng sydney = new LatLng(-34, 151);
        mMap.addMarker(new MarkerOptions().position(sydney).title("Marker in Sydney"));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));



    }
    private void requestPermission() {
        if (ActivityCompat.shouldShowRequestPermissionRationale(MapsActivity.this, android.Manifest.permission.ACCESS_FINE_LOCATION)) {

            ActivityCompat.requestPermissions(MapsActivity.this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        } else {

            ActivityCompat.requestPermissions(MapsActivity.this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        // super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    Task<FindCurrentPlaceResponse> placeResponse = placesClient.findCurrentPlace(request);
                    placeResponse.addOnCompleteListener(new OnCompleteListener<FindCurrentPlaceResponse>() {
                        @Override
                        public void onComplete(@NonNull Task<FindCurrentPlaceResponse> task) {
                            if (task.isSuccessful()){
                                FindCurrentPlaceResponse response = task.getResult();
                                for (PlaceLikelihood placeLikelihood : response.getPlaceLikelihoods()) {
                                    Log.i(TAG, String.format("Place '%s' has likelihood: %f",
                                            placeLikelihood.getPlace().getName(),
                                            placeLikelihood.getLikelihood()));
                                }
                            } else {
                                Exception exception = task.getException();
                                if (exception instanceof ApiException) {
                                    ApiException apiException = (ApiException) exception;
                                    Log.e(TAG, "Place not found: " + apiException.getStatusCode());
                                }
                            }
                        }
                    });
                    placeResponse.addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            e.printStackTrace();
                        }
                    });
                } else {

                    requestPermission();
                }

                break;
        }

    }

    @Override
    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
       List<UserLocationData> userLocationData =new ArrayList<UserLocationData>();
        userLocationData.clear();
      *//*  for(DataSnapshot  dataSnapshot1: dataSnapshot.child("2800").getChildren().iterator()){
            UserLocationData userLead = dataSnapshot1.getValue(UserLocationData.class);


        }*//*
        Iterator<DataSnapshot> iterator = dataSnapshot.child("2800").getChildren().iterator();

        while (iterator.hasNext()) {
            DataSnapshot dataSnapshot1=  iterator.next();
            UserLocationData userLead  = dataSnapshot1.getValue(UserLocationData.class);
            userLocationData.add(userLead);

            LatLng sydney = new LatLng(userLead.getmLatitude(), userLead.getmLongitude());
            mMap.addMarker(new MarkerOptions().position(sydney).title(Utility.longToStringWithTime(userLead.getCurrenyDate())));

        }
        LatLng sydney = new LatLng(userLocationData.get(0).getmLatitude(), userLocationData.get(0).getmLongitude());
       // mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));

        cameraPosition = new CameraPosition.Builder().target(sydney).zoom(8.5f).bearing(0).tilt(25).build();
        changeCamera(CameraUpdateFactory.newCameraPosition(cameraPosition), new GoogleMap.CancelableCallback() {
            @Override
            public void onFinish() {
                //    Toast.makeText(getBaseContext(), "Click on Direction button to navigate marriage locattion", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancel() {
                Toast.makeText(getBaseContext(), "Animation to  canceled", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onCancelled(@NonNull DatabaseError databaseError) {

    }
    private void changeCamera(CameraUpdate update, GoogleMap.CancelableCallback callback) {
        mMap.animateCamera(update, callback);
    }
}*/
