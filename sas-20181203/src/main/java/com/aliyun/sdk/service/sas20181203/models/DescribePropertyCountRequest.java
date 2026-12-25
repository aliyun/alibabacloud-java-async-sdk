// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribePropertyCountRequest} extends {@link RequestModel}
 *
 * <p>DescribePropertyCountRequest</p>
 */
public class DescribePropertyCountRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private String uuidList;

    private DescribePropertyCountRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePropertyCountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return uuidList
     */
    public String getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<DescribePropertyCountRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String type; 
        private String uuidList; 

        private Builder() {
            super();
        } 

        private Builder(DescribePropertyCountRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
            this.uuidList = request.uuidList;
        } 

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The fingerprint type. Separate multiple values with commas. Valid values:</p>
         * <ul>
         * <li><strong>port</strong>: Port.</li>
         * <li><strong>process</strong>: Process.</li>
         * <li><strong>software</strong>: Software.</li>
         * <li><strong>user</strong>: Account.</li>
         * <li><strong>cron</strong>: Scheduled task.</li>
         * <li><strong>sca</strong>: Middleware.</li>
         * <li><strong>web</strong>: Website.</li>
         * <li><strong>database</strong>: Database.</li>
         * <li><strong>lkm</strong>: Kernel module.</li>
         * <li><strong>autorun</strong>: Startup item.</li>
         * <li><strong>web_server</strong>: Web service.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>port,process</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The UUIDs of the assets to query. Separate multiple UUIDs with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>9658314a-7609-4426-afc4-2c924072****,
         * 9658314a-7609-4426-afc4-2c924072****</p>
         */
        public Builder uuidList(String uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public DescribePropertyCountRequest build() {
            return new DescribePropertyCountRequest(this);
        } 

    } 

}
