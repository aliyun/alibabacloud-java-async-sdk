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
 * {@link ModifySearchConditionRequest} extends {@link RequestModel}
 *
 * <p>ModifySearchConditionRequest</p>
 */
public class ModifySearchConditionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FilterConditions")
    private String filterConditions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private ModifySearchConditionRequest(Builder builder) {
        super(builder);
        this.filterConditions = builder.filterConditions;
        this.name = builder.name;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.sourceIp = builder.sourceIp;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifySearchConditionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return filterConditions
     */
    public String getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ModifySearchConditionRequest, Builder> {
        private String filterConditions; 
        private String name; 
        private Long resourceDirectoryAccountId; 
        private String sourceIp; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ModifySearchConditionRequest request) {
            super(request);
            this.filterConditions = request.filterConditions;
            this.name = request.name;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.sourceIp = request.sourceIp;
            this.type = request.type;
        } 

        /**
         * <p>The filter conditions. This parameter is in JSON format. Pay attention to the case sensitivity when you specify this parameter. This parameter contains the following fields:</p>
         * <ul>
         * <li><p><strong>filterParams</strong>: the filter parameters. This parameter is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><p><strong>label</strong>: the display name for search in the console.</p>
         * </li>
         * <li><p><strong>value</strong>: the filter parameter conditions. This parameter is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>name</strong>: the field of the filter condition. For more information about the valid values of this field, see the description.</li>
         * <li><strong>value</strong>: the value of the filter condition field.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p><strong>LogicalExp</strong>: the logical relationship between multiple filter conditions. Valid values:</p>
         * <ul>
         * <li><strong>OR</strong>: OR</li>
         * <li><strong>AND</strong>: AND<blockquote>
         * <p>Valid values of <strong>name</strong>:</p>
         * <ul>
         * <li>If <strong>Type</strong> is set to <strong>ecs</strong>, you can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</li>
         * <li>If <strong>Type</strong> is set to <strong>cloud_product</strong>, you can call the <a href="~~GetCloudAssetCriteria~~">GetCloudAssetCriteria</a> operation to query the supported search conditions.</li>
         * </ul>
         * </blockquote>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;filterParams&quot;: [
         *         {
         *             &quot;label&quot;: &quot;UUID：xxx&quot;,
         *             &quot;value&quot;: &quot;{&quot;name&quot;:&quot;uuidList&quot;,&quot;value&quot;:&quot;xxx&quot;}&quot;
         *         }
         *     ],
         *     &quot;LogicalExp&quot;: &quot;OR&quot;
         * }</p>
         */
        public Builder filterConditions(String filterConditions) {
            this.putQueryParameter("FilterConditions", filterConditions);
            this.filterConditions = filterConditions;
            return this;
        }

        /**
         * <p>The name of the common filter condition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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

        /**
         * <p>The source IP address of the request. You do not need to specify this parameter because the system automatically obtains it.</p>
         * 
         * <strong>example:</strong>
         * <p>27.223.XX.XX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>The asset type. Default value: <strong>ecs</strong>. Valid values:</p>
         * <ul>
         * <li><strong>ecs</strong>: server assets</li>
         * <li><strong>cloud_product</strong>: cloud services</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public ModifySearchConditionRequest build() {
            return new ModifySearchConditionRequest(this);
        } 

    } 

}
