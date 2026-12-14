// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DataStorageItem} extends {@link TeaModel}
 *
 * <p>DataStorageItem</p>
 */
public class DataStorageItem extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("dataType")
    private String dataType;

    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("storeName")
    private String storeName;

    @com.aliyun.core.annotation.NameInMap("storeType")
    private String storeType;

    private DataStorageItem(Builder builder) {
        this.dataType = builder.dataType;
        this.project = builder.project;
        this.regionId = builder.regionId;
        this.storeName = builder.storeName;
        this.storeType = builder.storeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataStorageItem create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataType
     */
    public String getDataType() {
        return this.dataType;
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return storeName
     */
    public String getStoreName() {
        return this.storeName;
    }

    /**
     * @return storeType
     */
    public String getStoreType() {
        return this.storeType;
    }

    public static final class Builder {
        private String dataType; 
        private String project; 
        private String regionId; 
        private String storeName; 
        private String storeType; 

        private Builder() {
        } 

        private Builder(DataStorageItem model) {
            this.dataType = model.dataType;
            this.project = model.project;
            this.regionId = model.regionId;
            this.storeName = model.storeName;
            this.storeType = model.storeType;
        } 

        /**
         * <p>The category of the stored data. For example, trace indicates Tracing Analysis data, and metric indicates metric data.</p>
         * 
         * <strong>example:</strong>
         * <p>trace</p>
         */
        public Builder dataType(String dataType) {
            this.dataType = dataType;
            return this;
        }

        /**
         * <p>The name of the Simple Log Service (SLS) project to which the data belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>proj-xtrace-xxxxx</p>
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * <p>The ID of the region where the storage project is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the store, which represents the name of a Logstore or Metricstore. The storage type is specified by storeType.</p>
         * 
         * <strong>example:</strong>
         * <p>logstore-tracing</p>
         */
        public Builder storeName(String storeName) {
            this.storeName = storeName;
            return this;
        }

        /**
         * <p>The storage type. For example, logStore indicates a Logstore, and metricStore indicates a Metricstore.</p>
         * 
         * <strong>example:</strong>
         * <p>logStore</p>
         */
        public Builder storeType(String storeType) {
            this.storeType = storeType;
            return this;
        }

        public DataStorageItem build() {
            return new DataStorageItem(this);
        } 

    } 

}
