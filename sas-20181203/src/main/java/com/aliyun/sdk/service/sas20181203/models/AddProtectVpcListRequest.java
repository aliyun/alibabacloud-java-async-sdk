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
 * {@link AddProtectVpcListRequest} extends {@link RequestModel}
 *
 * <p>AddProtectVpcListRequest</p>
 */
public class AddProtectVpcListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddVpcInstanceIdList")
    private String addVpcInstanceIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DelVpcInstanceIdList")
    private String delVpcInstanceIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private AddProtectVpcListRequest(Builder builder) {
        super(builder);
        this.addVpcInstanceIdList = builder.addVpcInstanceIdList;
        this.delVpcInstanceIdList = builder.delVpcInstanceIdList;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddProtectVpcListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addVpcInstanceIdList
     */
    public String getAddVpcInstanceIdList() {
        return this.addVpcInstanceIdList;
    }

    /**
     * @return delVpcInstanceIdList
     */
    public String getDelVpcInstanceIdList() {
        return this.delVpcInstanceIdList;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<AddProtectVpcListRequest, Builder> {
        private String addVpcInstanceIdList; 
        private String delVpcInstanceIdList; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(AddProtectVpcListRequest request) {
            super(request);
            this.addVpcInstanceIdList = request.addVpcInstanceIdList;
            this.delVpcInstanceIdList = request.delVpcInstanceIdList;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The list of VPC-connected instance IDs to add.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeVpcList~~">DescribeVpcList</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vpc-bp1vnpgotyzay6p5i****&quot;,&quot;vpc-bp1vnpgotyzay6p5i****&quot;]</p>
         */
        public Builder addVpcInstanceIdList(String addVpcInstanceIdList) {
            this.putQueryParameter("AddVpcInstanceIdList", addVpcInstanceIdList);
            this.addVpcInstanceIdList = addVpcInstanceIdList;
            return this;
        }

        /**
         * <p>The list of VPC-connected instance IDs to delete.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeVpcList~~">DescribeVpcList</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vpc-bp1vnpgotyzay6p5i****&quot;,&quot;vpc-bp1vnpgotyzay6p5i****&quot;]</p>
         */
        public Builder delVpcInstanceIdList(String delVpcInstanceIdList) {
            this.putQueryParameter("DelVpcInstanceIdList", delVpcInstanceIdList);
            this.delVpcInstanceIdList = delVpcInstanceIdList;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public AddProtectVpcListRequest build() {
            return new AddProtectVpcListRequest(this);
        } 

    } 

}
