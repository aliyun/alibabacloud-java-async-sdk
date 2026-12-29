// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cbn20170912.models;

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
 * {@link ListVpcRelatedTransitRouterAttachmentsResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcRelatedTransitRouterAttachmentsResponseBody</p>
 */
public class ListVpcRelatedTransitRouterAttachmentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RelatedTransitRouterAttachments")
    private java.util.List<RelatedTransitRouterAttachments> relatedTransitRouterAttachments;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListVpcRelatedTransitRouterAttachmentsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.relatedTransitRouterAttachments = builder.relatedTransitRouterAttachments;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcRelatedTransitRouterAttachmentsResponseBody create() {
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
     * @return relatedTransitRouterAttachments
     */
    public java.util.List<RelatedTransitRouterAttachments> getRelatedTransitRouterAttachments() {
        return this.relatedTransitRouterAttachments;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<RelatedTransitRouterAttachments> relatedTransitRouterAttachments; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListVpcRelatedTransitRouterAttachmentsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.relatedTransitRouterAttachments = model.relatedTransitRouterAttachments;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of entries per page used in this query. This value is consistent with the pagination limit in the request and does not represent the actual number of entries returned on the current page. The number of entries on the current page is the length of the RelatedTransitRouterAttachments array.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for querying the next page. A non-empty string indicates that there is a next page, and this value should be passed as is in the next request. An empty string indicates that the query is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>97c506063332b770****************</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of transit router connections associated with the specified VPC.</p>
         */
        public Builder relatedTransitRouterAttachments(java.util.List<RelatedTransitRouterAttachments> relatedTransitRouterAttachments) {
            this.relatedTransitRouterAttachments = relatedTransitRouterAttachments;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>01A2AADB-<strong><strong>-</strong></strong>-****-********F820</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of connections that meet the query conditions. This value does not change with the current page size.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBody build() {
            return new ListVpcRelatedTransitRouterAttachmentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcRelatedTransitRouterAttachmentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcRelatedTransitRouterAttachmentsResponseBody</p>
     */
    public static class RelatedTransitRouterAttachments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CenId")
        private String cenId;

        @com.aliyun.core.annotation.NameInMap("CenOwnerId")
        private Long cenOwnerId;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TransitRouterAttachmentDescription")
        private String transitRouterAttachmentDescription;

        @com.aliyun.core.annotation.NameInMap("TransitRouterAttachmentId")
        private String transitRouterAttachmentId;

        @com.aliyun.core.annotation.NameInMap("TransitRouterAttachmentName")
        private String transitRouterAttachmentName;

        @com.aliyun.core.annotation.NameInMap("TransitRouterId")
        private String transitRouterId;

        private RelatedTransitRouterAttachments(Builder builder) {
            this.cenId = builder.cenId;
            this.cenOwnerId = builder.cenOwnerId;
            this.creationTime = builder.creationTime;
            this.resourceType = builder.resourceType;
            this.status = builder.status;
            this.transitRouterAttachmentDescription = builder.transitRouterAttachmentDescription;
            this.transitRouterAttachmentId = builder.transitRouterAttachmentId;
            this.transitRouterAttachmentName = builder.transitRouterAttachmentName;
            this.transitRouterId = builder.transitRouterId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RelatedTransitRouterAttachments create() {
            return builder().build();
        }

        /**
         * @return cenId
         */
        public String getCenId() {
            return this.cenId;
        }

        /**
         * @return cenOwnerId
         */
        public Long getCenOwnerId() {
            return this.cenOwnerId;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return transitRouterAttachmentDescription
         */
        public String getTransitRouterAttachmentDescription() {
            return this.transitRouterAttachmentDescription;
        }

        /**
         * @return transitRouterAttachmentId
         */
        public String getTransitRouterAttachmentId() {
            return this.transitRouterAttachmentId;
        }

        /**
         * @return transitRouterAttachmentName
         */
        public String getTransitRouterAttachmentName() {
            return this.transitRouterAttachmentName;
        }

        /**
         * @return transitRouterId
         */
        public String getTransitRouterId() {
            return this.transitRouterId;
        }

        public static final class Builder {
            private String cenId; 
            private Long cenOwnerId; 
            private String creationTime; 
            private String resourceType; 
            private String status; 
            private String transitRouterAttachmentDescription; 
            private String transitRouterAttachmentId; 
            private String transitRouterAttachmentName; 
            private String transitRouterId; 

            private Builder() {
            } 

            private Builder(RelatedTransitRouterAttachments model) {
                this.cenId = model.cenId;
                this.cenOwnerId = model.cenOwnerId;
                this.creationTime = model.creationTime;
                this.resourceType = model.resourceType;
                this.status = model.status;
                this.transitRouterAttachmentDescription = model.transitRouterAttachmentDescription;
                this.transitRouterAttachmentId = model.transitRouterAttachmentId;
                this.transitRouterAttachmentName = model.transitRouterAttachmentName;
                this.transitRouterId = model.transitRouterId;
            } 

            /**
             * <p>The ID of the CEN instance to which the connection belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cen-nzj7********gw1j3</p>
             */
            public Builder cenId(String cenId) {
                this.cenId = cenId;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud account to which the Cloud Enterprise Network (CEN) instance of the connection belongs. This account may be different from the account to which the VPC belongs or the account of the caller.</p>
             * 
             * <strong>example:</strong>
             * <p>111527******5589</p>
             */
            public Builder cenOwnerId(Long cenOwnerId) {
                this.cenOwnerId = cenOwnerId;
                return this;
            }

            /**
             * <p>The time when the transit router connection was created. The time is displayed in ISO 8601 standard format and in UTC. Format: YYYY-MM-DDThh:mmZ.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-18T05:35Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The type of the resource associated with the connection. For example, VPC indicates a virtual private cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>VPC</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The status of the transit router connection.</p>
             * 
             * <strong>example:</strong>
             * <p>Attached</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The description of the transit router connection.</p>
             * 
             * <strong>example:</strong>
             * <p>Transit router connection used to connect the business VPC</p>
             */
            public Builder transitRouterAttachmentDescription(String transitRouterAttachmentDescription) {
                this.transitRouterAttachmentDescription = transitRouterAttachmentDescription;
                return this;
            }

            /**
             * <p>The ID of the transit router connection.</p>
             * 
             * <strong>example:</strong>
             * <p>tr-attach-l6nm********q4dil</p>
             */
            public Builder transitRouterAttachmentId(String transitRouterAttachmentId) {
                this.transitRouterAttachmentId = transitRouterAttachmentId;
                return this;
            }

            /**
             * <p>The name of the transit router connection.</p>
             * 
             * <strong>example:</strong>
             * <p>business-vpc-attachment</p>
             */
            public Builder transitRouterAttachmentName(String transitRouterAttachmentName) {
                this.transitRouterAttachmentName = transitRouterAttachmentName;
                return this;
            }

            /**
             * <p>The ID of the transit router instance to which the connection belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>tr-hn3i********aau</p>
             */
            public Builder transitRouterId(String transitRouterId) {
                this.transitRouterId = transitRouterId;
                return this;
            }

            public RelatedTransitRouterAttachments build() {
                return new RelatedTransitRouterAttachments(this);
            } 

        } 

    }
}
