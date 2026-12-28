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
 * {@link ModifyClearLogstoreStorageRequest} extends {@link RequestModel}
 *
 * <p>ModifyClearLogstoreStorageRequest</p>
 */
public class ModifyClearLogstoreStorageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("From")
    private String from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserLogStore")
    private String userLogStore;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserProject")
    private String userProject;

    private ModifyClearLogstoreStorageRequest(Builder builder) {
        super(builder);
        this.from = builder.from;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.userLogStore = builder.userLogStore;
        this.userProject = builder.userProject;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyClearLogstoreStorageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return userLogStore
     */
    public String getUserLogStore() {
        return this.userLogStore;
    }

    /**
     * @return userProject
     */
    public String getUserProject() {
        return this.userProject;
    }

    public static final class Builder extends Request.Builder<ModifyClearLogstoreStorageRequest, Builder> {
        private String from; 
        private String lang; 
        private Long resourceDirectoryAccountId; 
        private String userLogStore; 
        private String userProject; 

        private Builder() {
            super();
        } 

        private Builder(ModifyClearLogstoreStorageRequest request) {
            super(request);
            this.from = request.from;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.userLogStore = request.userLogStore;
            this.userProject = request.userProject;
        } 

        /**
         * <p>The request source identifier. Set the value to <strong>sas</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>sas</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("From", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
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
         * <p>The name of the Logstore for user logs.</p>
         * 
         * <strong>example:</strong>
         * <p>sas_sls_storage</p>
         */
        public Builder userLogStore(String userLogStore) {
            this.putQueryParameter("UserLogStore", userLogStore);
            this.userLogStore = userLogStore;
            return this;
        }

        /**
         * <p>The user project.</p>
         * 
         * <strong>example:</strong>
         * <p>sas-log-1234(uid)-cn-hangzhou</p>
         */
        public Builder userProject(String userProject) {
            this.putQueryParameter("UserProject", userProject);
            this.userProject = userProject;
            return this;
        }

        @Override
        public ModifyClearLogstoreStorageRequest build() {
            return new ModifyClearLogstoreStorageRequest(this);
        } 

    } 

}
