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
 * {@link ModifyWebPathRequest} extends {@link RequestModel}
 *
 * <p>ModifyWebPathRequest</p>
 */
public class ModifyWebPathRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Config")
    private String config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Target")
    private String target;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private ModifyWebPathRequest(Builder builder) {
        super(builder);
        this.config = builder.config;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.target = builder.target;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyWebPathRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return target
     */
    public String getTarget() {
        return this.target;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ModifyWebPathRequest, Builder> {
        private String config; 
        private Long resourceDirectoryAccountId; 
        private String target; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ModifyWebPathRequest request) {
            super(request);
            this.config = request.config;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.target = request.target;
            this.type = request.type;
        } 

        /**
         * <p>The web path configuration information in JSON format. The JSON string contains the following fields:</p>
         * <ul>
         * <li><strong>webPathType</strong>: the web path type.</li>
         * <li><strong>webPath</strong>: the web path.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;webPathType&quot;: &quot;customize&quot;,
         *       &quot;webPath&quot;: &quot;/root/www****&quot;
         * }</p>
         */
        public Builder config(String config) {
            this.putQueryParameter("Config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
         * <p>The asset protected by web directory protection in JSON format. The JSON string contains the following fields:</p>
         * <ul>
         * <li><strong>target</strong>: the protected asset.</li>
         * <li><strong>targetType</strong>: the asset type. Set the value to uuid.</li>
         * <li><strong>flag</strong>: the operation type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;target&quot;:&quot;0186127a-d33e-4d0c-94fb-8f25f87bc69f&quot;,&quot;targetType&quot;:&quot;uuid&quot;,&quot;flag&quot;:&quot;add&quot;}]</p>
         */
        public Builder target(String target) {
            this.putQueryParameter("Target", target);
            this.target = target;
            return this;
        }

        /**
         * <p>The configuration type. Set the value to <strong>web_path</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>web_path</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public ModifyWebPathRequest build() {
            return new ModifyWebPathRequest(this);
        } 

    } 

}
