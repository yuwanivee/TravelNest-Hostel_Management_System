package com.AddHotel;

public class hotel {
    private int idhotel;
    private String hotelName;
    private String hotelType;
    private String hDescription;
    private String himage;
    
    public hotel(int id, String name, String type, String description,String himage) {
        this.idhotel = id;
        this.hotelName = name;
        this.hotelType = type;
        this.hDescription = description;
        this.himage=himage;
    }
    public int getIdhotel() {
        return idhotel;
    }

    public String getHotelName() {
		return hotelName;
	}

	public String getHotelType() {
		return hotelType;
	}

	public String gethDescription() {
		return hDescription;
	}

	public void setIdhotel(int idhotel) {
		this.idhotel = idhotel;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public void setHotelType(String hotelType) {
		this.hotelType = hotelType;
	}

	public void sethDescription(String hDescription) {
		this.hDescription = hDescription;
	}
    public String getHimage() {
        return himage;
    }

    public void setHimage(String himage) {
        this.himage = himage;
    }
}

	


