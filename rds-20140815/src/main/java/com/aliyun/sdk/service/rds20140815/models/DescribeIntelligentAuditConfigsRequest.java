// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeIntelligentAuditConfigsRequest} extends {@link RequestModel}
 *
 * <p>DescribeIntelligentAuditConfigsRequest</p>
 */
public class DescribeIntelligentAuditConfigsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuditStatus")
    private String auditStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceNames")
    private String DBInstanceNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    private DescribeIntelligentAuditConfigsRequest(Builder builder) {
        super(builder);
        this.auditStatus = builder.auditStatus;
        this.DBInstanceNames = builder.DBInstanceNames;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntelligentAuditConfigsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return auditStatus
     */
    public String getAuditStatus() {
        return this.auditStatus;
    }

    /**
     * @return DBInstanceNames
     */
    public String getDBInstanceNames() {
        return this.DBInstanceNames;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<DescribeIntelligentAuditConfigsRequest, Builder> {
        private String auditStatus; 
        private String DBInstanceNames; 
        private Integer maxResults; 
        private String nextToken; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeIntelligentAuditConfigsRequest request) {
            super(request);
            this.auditStatus = request.auditStatus;
            this.DBInstanceNames = request.DBInstanceNames;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The configuration status filter for discovery mode. If this parameter is not specified, the server processes it as ACTIVE by default.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        public Builder auditStatus(String auditStatus) {
            this.putQueryParameter("AuditStatus", auditStatus);
            this.auditStatus = auditStatus;
            return this;
        }

        /**
         * <p>The list of instance IDs. Separate multiple IDs with commas. You can specify up to 100 instance IDs. If this parameter is left empty, the system discovers the instances for which SQL analysis is enabled in the current region under the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5xxxxxxx,rm-bp1xxxxxxx</p>
         */
        public Builder DBInstanceNames(String DBInstanceNames) {
            this.putQueryParameter("DBInstanceNames", DBInstanceNames);
            this.DBInstanceNames = DBInstanceNames;
            return this;
        }

        /**
         * <p>The maximum number of instances per page in discovery mode. If this parameter is not specified, the server processes it as 100 by default. The maximum value is 500.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor for discovery mode. Do not specify this parameter in the first request. For subsequent requests, pass the NextToken value returned in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The region ID. This parameter is required in discovery mode and recommended in specified instance mode.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public DescribeIntelligentAuditConfigsRequest build() {
            return new DescribeIntelligentAuditConfigsRequest(this);
        } 

    } 

}
