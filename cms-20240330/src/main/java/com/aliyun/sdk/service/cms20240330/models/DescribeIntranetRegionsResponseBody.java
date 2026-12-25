// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DescribeIntranetRegionsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeIntranetRegionsResponseBody</p>
 */
public class DescribeIntranetRegionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("regions")
    private java.util.List<Regions> regions;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private DescribeIntranetRegionsResponseBody(Builder builder) {
        this.message = builder.message;
        this.regions = builder.regions;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntranetRegionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return regions
     */
    public java.util.List<Regions> getRegions() {
        return this.regions;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String message; 
        private java.util.List<Regions> regions; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeIntranetRegionsResponseBody model) {
            this.message = model.message;
            this.regions = model.regions;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result message of the region query.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The list of regions that support internal network probing.</p>
         */
        public Builder regions(java.util.List<Regions> regions) {
            this.regions = regions;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>12A3B4C5-6789-4D0E-9ABC-12DE3F456A7B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the region query is successful. A value of <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeIntranetRegionsResponseBody build() {
            return new DescribeIntranetRegionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeIntranetRegionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIntranetRegionsResponseBody</p>
     */
    public static class Regions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("regionCN")
        private String regionCN;

        @com.aliyun.core.annotation.NameInMap("regionEN")
        private String regionEN;

        private Regions(Builder builder) {
            this.regionCN = builder.regionCN;
            this.regionEN = builder.regionEN;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Regions create() {
            return builder().build();
        }

        /**
         * @return regionCN
         */
        public String getRegionCN() {
            return this.regionCN;
        }

        /**
         * @return regionEN
         */
        public String getRegionEN() {
            return this.regionEN;
        }

        public static final class Builder {
            private String regionCN; 
            private String regionEN; 

            private Builder() {
            } 

            private Builder(Regions model) {
                this.regionCN = model.regionCN;
                this.regionEN = model.regionEN;
            } 

            /**
             * <p>The display name of the region, which is the configured Chinese name for the region.</p>
             * 
             * <strong>example:</strong>
             * <p>柔佛州</p>
             */
            public Builder regionCN(String regionCN) {
                this.regionCN = regionCN;
                return this;
            }

            /**
             * <p>The ID of the region that supports internal network probing.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-southeast-8</p>
             */
            public Builder regionEN(String regionEN) {
                this.regionEN = regionEN;
                return this;
            }

            public Regions build() {
                return new Regions(this);
            } 

        } 

    }
}
