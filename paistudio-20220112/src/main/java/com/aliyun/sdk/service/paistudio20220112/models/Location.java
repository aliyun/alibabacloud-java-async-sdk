// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link Location} extends {@link TeaModel}
 *
 * <p>Location</p>
 */
public class Location extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("LocationType")
    private String locationType;

    @com.aliyun.core.annotation.NameInMap("LocationValue")
    private java.util.Map<String, ?> locationValue;

    private Location(Builder builder) {
        this.locationType = builder.locationType;
        this.locationValue = builder.locationValue;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Location create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return locationType
     */
    public String getLocationType() {
        return this.locationType;
    }

    /**
     * @return locationValue
     */
    public java.util.Map<String, ?> getLocationValue() {
        return this.locationValue;
    }

    public static final class Builder {
        private String locationType; 
        private java.util.Map<String, ?> locationValue; 

        private Builder() {
        } 

        private Builder(Location model) {
            this.locationType = model.locationType;
            this.locationValue = model.locationValue;
        } 

        /**
         * <p>The code address type. Valid values: OSS and NAS.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        public Builder locationType(String locationType) {
            this.locationType = locationType;
            return this;
        }

        /**
         * <p>The code path.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Endpoint&quot;:&quot;oss-cn-hangzhou.aliyuncs.com&quot;,&quot;Bucket&quot;:&quot;bucket-name&quot;,&quot;Key&quot;:&quot;/code/&quot;}</p>
         */
        public Builder locationValue(java.util.Map<String, ?> locationValue) {
            this.locationValue = locationValue;
            return this;
        }

        public Location build() {
            return new Location(this);
        } 

    } 

}
