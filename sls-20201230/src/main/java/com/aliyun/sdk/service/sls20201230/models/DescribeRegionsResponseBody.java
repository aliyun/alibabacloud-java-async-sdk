// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link DescribeRegionsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRegionsResponseBody</p>
 */
public class DescribeRegionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("regions")
    private java.util.List<Regions> regions;

    private DescribeRegionsResponseBody(Builder builder) {
        this.regions = builder.regions;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRegionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regions
     */
    public java.util.List<Regions> getRegions() {
        return this.regions;
    }

    public static final class Builder {
        private java.util.List<Regions> regions; 

        private Builder() {
        } 

        private Builder(DescribeRegionsResponseBody model) {
            this.regions = model.regions;
        } 

        /**
         * <p>The region ID.</p>
         */
        public Builder regions(java.util.List<Regions> regions) {
            this.regions = regions;
            return this;
        }

        public DescribeRegionsResponseBody build() {
            return new DescribeRegionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRegionsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRegionsResponseBody</p>
     */
    public static class Regions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataRedundancyType")
        private java.util.List<String> dataRedundancyType;

        @com.aliyun.core.annotation.NameInMap("internalEndpoint")
        private String internalEndpoint;

        @com.aliyun.core.annotation.NameInMap("internetEndpoint")
        private String internetEndpoint;

        @com.aliyun.core.annotation.NameInMap("intranetEndpoint")
        private String intranetEndpoint;

        @com.aliyun.core.annotation.NameInMap("localName")
        private String localName;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        private Regions(Builder builder) {
            this.dataRedundancyType = builder.dataRedundancyType;
            this.internalEndpoint = builder.internalEndpoint;
            this.internetEndpoint = builder.internetEndpoint;
            this.intranetEndpoint = builder.intranetEndpoint;
            this.localName = builder.localName;
            this.region = builder.region;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Regions create() {
            return builder().build();
        }

        /**
         * @return dataRedundancyType
         */
        public java.util.List<String> getDataRedundancyType() {
            return this.dataRedundancyType;
        }

        /**
         * @return internalEndpoint
         */
        public String getInternalEndpoint() {
            return this.internalEndpoint;
        }

        /**
         * @return internetEndpoint
         */
        public String getInternetEndpoint() {
            return this.internetEndpoint;
        }

        /**
         * @return intranetEndpoint
         */
        public String getIntranetEndpoint() {
            return this.intranetEndpoint;
        }

        /**
         * @return localName
         */
        public String getLocalName() {
            return this.localName;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        public static final class Builder {
            private java.util.List<String> dataRedundancyType; 
            private String internalEndpoint; 
            private String internetEndpoint; 
            private String intranetEndpoint; 
            private String localName; 
            private String region; 

            private Builder() {
            } 

            private Builder(Regions model) {
                this.dataRedundancyType = model.dataRedundancyType;
                this.internalEndpoint = model.internalEndpoint;
                this.internetEndpoint = model.internetEndpoint;
                this.intranetEndpoint = model.intranetEndpoint;
                this.localName = model.localName;
                this.region = model.region;
            } 

            /**
             * <p>The data redundancy type.</p>
             */
            public Builder dataRedundancyType(java.util.List<String> dataRedundancyType) {
                this.dataRedundancyType = dataRedundancyType;
                return this;
            }

            /**
             * <p>The Simple Log Service VPC internal endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-internal.log.aliyuncs.com</p>
             */
            public Builder internalEndpoint(String internalEndpoint) {
                this.internalEndpoint = internalEndpoint;
                return this;
            }

            /**
             * <p>The Simple Log Service public endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou.log.aliyuncs.com</p>
             */
            public Builder internetEndpoint(String internetEndpoint) {
                this.internetEndpoint = internetEndpoint;
                return this;
            }

            /**
             * <p>The Simple Log Service internal endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-intranet.log.aliyuncs.com</p>
             */
            public Builder intranetEndpoint(String intranetEndpoint) {
                this.intranetEndpoint = intranetEndpoint;
                return this;
            }

            /**
             * <p>The Simple Log Service region name.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou)</p>
             */
            public Builder localName(String localName) {
                this.localName = localName;
                return this;
            }

            /**
             * <p>SLS region</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            public Regions build() {
                return new Regions(this);
            } 

        } 

    }
}
