// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link ListReplicaEdgeSupportedResponseBody} extends {@link TeaModel}
 *
 * <p>ListReplicaEdgeSupportedResponseBody</p>
 */
public class ListReplicaEdgeSupportedResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SupportedRegions")
    private java.util.List<SupportedRegions> supportedRegions;

    private ListReplicaEdgeSupportedResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.supportedRegions = builder.supportedRegions;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListReplicaEdgeSupportedResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return supportedRegions
     */
    public java.util.List<SupportedRegions> getSupportedRegions() {
        return this.supportedRegions;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<SupportedRegions> supportedRegions; 

        private Builder() {
        } 

        private Builder(ListReplicaEdgeSupportedResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.supportedRegions = model.supportedRegions;
        } 

        /**
         * <p>The maximum number of entries per page for a paged query.</p>
         * <p>Valid values: 1 to 500.</p>
         * <p>Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. An empty NextToken indicates that no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>e71d8a535bd9c****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The collection of region information.</p>
         */
        public Builder supportedRegions(java.util.List<SupportedRegions> supportedRegions) {
            this.supportedRegions = supportedRegions;
            return this;
        }

        public ListReplicaEdgeSupportedResponseBody build() {
            return new ListReplicaEdgeSupportedResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListReplicaEdgeSupportedResponseBody} extends {@link TeaModel}
     *
     * <p>ListReplicaEdgeSupportedResponseBody</p>
     */
    public static class Zones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SupportRtc")
        private Boolean supportRtc;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Zones(Builder builder) {
            this.supportRtc = builder.supportRtc;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Zones create() {
            return builder().build();
        }

        /**
         * @return supportRtc
         */
        public Boolean getSupportRtc() {
            return this.supportRtc;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private Boolean supportRtc; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Zones model) {
                this.supportRtc = model.supportRtc;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>Specifies whether replication time control (RTC) is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder supportRtc(Boolean supportRtc) {
                this.supportRtc = supportRtc;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-i</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Zones build() {
                return new Zones(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListReplicaEdgeSupportedResponseBody} extends {@link TeaModel}
     *
     * <p>ListReplicaEdgeSupportedResponseBody</p>
     */
    public static class SupportedRegions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Zones")
        private java.util.List<Zones> zones;

        private SupportedRegions(Builder builder) {
            this.regionId = builder.regionId;
            this.zones = builder.zones;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedRegions create() {
            return builder().build();
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return zones
         */
        public java.util.List<Zones> getZones() {
            return this.zones;
        }

        public static final class Builder {
            private String regionId; 
            private java.util.List<Zones> zones; 

            private Builder() {
            } 

            private Builder(SupportedRegions model) {
                this.regionId = model.regionId;
                this.zones = model.zones;
            } 

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The collection of zone information.</p>
             */
            public Builder zones(java.util.List<Zones> zones) {
                this.zones = zones;
                return this;
            }

            public SupportedRegions build() {
                return new SupportedRegions(this);
            } 

        } 

    }
}
