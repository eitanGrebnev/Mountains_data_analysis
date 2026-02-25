public class Mountains {
    private String country;
    private String type;
    private String name;
    private double longitude;
    private double latitude;
    private double elevation;

    public Mountains(String country, String type, String name, double longitude, double latitude, double elevation) {
        this.country = country;
        this.type = type;
        this.name = name;
        this.longitude = longitude;
        this.latitude = latitude;
        this.elevation = elevation;
    }

    public boolean isValid() {
        return isValidCountry() && isValidType() && isValidName() &&
               isValidLatitude() && isValidLongitude() && isValidElevation();
    }

    private boolean isValidCountry() {
        return true;
    }

    private boolean isValidType() {
      
   
      
        if (type.equals("Mountain") || type.equals("Volcano"))
      {
        return true;
      } else {
        return false;
      }
    }

    private boolean isValidName() {
        return true;
    }

    private boolean isValidLatitude() {
        if (latitude >= 0 && latitude <= 180)
        {
        return true;
        } else {
            return false;
        }
    }

    private boolean isValidLongitude() {
        if (longitude >= -180 && longitude <= 180)
        {
        return true;
        } else {
            return false;
        }
    }

    private boolean isValidElevation() {
        return true;
    }
}
