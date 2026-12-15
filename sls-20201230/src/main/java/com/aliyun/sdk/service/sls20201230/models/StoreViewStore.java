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
 * {@link StoreViewStore} extends {@link TeaModel}
 *
 * <p>StoreViewStore</p>
 */
public class StoreViewStore extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("accountId")
    private String accountId;

    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    @com.aliyun.core.annotation.NameInMap("storeName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String storeName;

    private StoreViewStore(Builder builder) {
        this.accountId = builder.accountId;
        this.project = builder.project;
        this.query = builder.query;
        this.storeName = builder.storeName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StoreViewStore create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountId
     */
    public String getAccountId() {
        return this.accountId;
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return storeName
     */
    public String getStoreName() {
        return this.storeName;
    }

    public static final class Builder {
        private String accountId; 
        private String project; 
        private String query; 
        private String storeName; 

        private Builder() {
        } 

        private Builder(StoreViewStore model) {
            this.accountId = model.accountId;
            this.project = model.project;
            this.query = model.query;
            this.storeName = model.storeName;
        } 

        /**
         * <p>The Alibaba Cloud account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1033492918376035</p>
         */
        public Builder accountId(String accountId) {
            this.accountId = accountId;
            return this;
        }

        /**
         * <p>The project name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * <p>The query and filter statement.</p>
         * 
         * <strong>example:</strong>
         * <p>job: IT | select name, age, gender from log</p>
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * <p>The Logstore or Metricstore name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-logstore</p>
         */
        public Builder storeName(String storeName) {
            this.storeName = storeName;
            return this;
        }

        public StoreViewStore build() {
            return new StoreViewStore(this);
        } 

    } 

}
