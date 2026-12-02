// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeProtectionGroupsRequest} extends {@link RequestModel}
 *
 * <p>DescribeProtectionGroupsRequest</p>
 */
public class DescribeProtectionGroupsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Directions")
    private String directions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private String groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RemoteCloudId")
    private String remoteCloudId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReplicationTypes")
    private String replicationTypes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairTypes")
    private String sitePairTypes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Statuses")
    private String statuses;

    private DescribeProtectionGroupsRequest(Builder builder) {
        super(builder);
        this.directions = builder.directions;
        this.groupId = builder.groupId;
        this.name = builder.name;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.remoteCloudId = builder.remoteCloudId;
        this.replicationTypes = builder.replicationTypes;
        this.sitePairId = builder.sitePairId;
        this.sitePairTypes = builder.sitePairTypes;
        this.statuses = builder.statuses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionGroupsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return directions
     */
    public String getDirections() {
        return this.directions;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return remoteCloudId
     */
    public String getRemoteCloudId() {
        return this.remoteCloudId;
    }

    /**
     * @return replicationTypes
     */
    public String getReplicationTypes() {
        return this.replicationTypes;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    /**
     * @return sitePairTypes
     */
    public String getSitePairTypes() {
        return this.sitePairTypes;
    }

    /**
     * @return statuses
     */
    public String getStatuses() {
        return this.statuses;
    }

    public static final class Builder extends Request.Builder<DescribeProtectionGroupsRequest, Builder> {
        private String directions; 
        private String groupId; 
        private String name; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String remoteCloudId; 
        private String replicationTypes; 
        private String sitePairId; 
        private String sitePairTypes; 
        private String statuses; 

        private Builder() {
            super();
        } 

        private Builder(DescribeProtectionGroupsRequest request) {
            super(request);
            this.directions = request.directions;
            this.groupId = request.groupId;
            this.name = request.name;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.remoteCloudId = request.remoteCloudId;
            this.replicationTypes = request.replicationTypes;
            this.sitePairId = request.sitePairId;
            this.sitePairTypes = request.sitePairTypes;
            this.statuses = request.statuses;
        } 

        /**
         * <p>Filters by the replication direction of the protection group. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
         * <ul>
         * <li>FORWARD: forward replication (from production to disaster recovery)</li>
         * <li>REVERSED: reverse replication (from disaster recovery to production)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FORWARD,REVERSED</p>
         */
        public Builder directions(String directions) {
            this.putBodyParameter("Directions", directions);
            this.directions = directions;
            return this;
        }

        /**
         * <p>The ID of the protection group.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0006k0i2oc2uokiikou2</p>
         */
        public Builder groupId(String groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>PG-hkg-example</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The page number of the current page in a paged query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putBodyParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page in a paged query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the peer cloud site.</p>
         * 
         * <strong>example:</strong>
         * <p>uniq</p>
         */
        public Builder remoteCloudId(String remoteCloudId) {
            this.putBodyParameter("RemoteCloudId", remoteCloudId);
            this.remoteCloudId = remoteCloudId;
            return this;
        }

        /**
         * <p>Filters by replication technology type. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
         * <ul>
         * <li>hdr_ebs: cloud disk asynchronous replication disaster recovery</li>
         * <li>hdr_cdp: continuous replication disaster recovery</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hdr_ebs,hdr_cdp</p>
         */
        public Builder replicationTypes(String replicationTypes) {
            this.putBodyParameter("ReplicationTypes", replicationTypes);
            this.replicationTypes = replicationTypes;
            return this;
        }

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putBodyParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        /**
         * <p>Filters by disaster recovery type. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
         * <ul>
         * <li>zone2zone: cross-zone disaster recovery</li>
         * <li>cloud2cloud: cross-region disaster recovery</li>
         * <li>cross2cloud: cross-cloud disaster recovery</li>
         * <li>onpremise2cloud: on-premises to Alibaba Cloud</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zone2zone,cloud2cloud</p>
         */
        public Builder sitePairTypes(String sitePairTypes) {
            this.putBodyParameter("SitePairTypes", sitePairTypes);
            this.sitePairTypes = sitePairTypes;
            return this;
        }

        /**
         * <p>Filters by the status of the protection group. Separate multiple values with commas. A JSON array string is also supported. For more information about valid values, see the description of the Status field for protection groups.</p>
         * 
         * <strong>example:</strong>
         * <p>replicating,failovered</p>
         */
        public Builder statuses(String statuses) {
            this.putBodyParameter("Statuses", statuses);
            this.statuses = statuses;
            return this;
        }

        @Override
        public DescribeProtectionGroupsRequest build() {
            return new DescribeProtectionGroupsRequest(this);
        } 

    } 

}
