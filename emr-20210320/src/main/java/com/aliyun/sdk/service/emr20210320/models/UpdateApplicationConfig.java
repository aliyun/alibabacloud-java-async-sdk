// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link UpdateApplicationConfig} extends {@link TeaModel}
 *
 * <p>UpdateApplicationConfig</p>
 */
public class UpdateApplicationConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ConfigDescription")
    private String configDescription;

    @com.aliyun.core.annotation.NameInMap("ConfigFileName")
    private String configFileName;

    @com.aliyun.core.annotation.NameInMap("ConfigItemKey")
    private String configItemKey;

    @com.aliyun.core.annotation.NameInMap("ConfigItemValue")
    private String configItemValue;

    private UpdateApplicationConfig(Builder builder) {
        this.configDescription = builder.configDescription;
        this.configFileName = builder.configFileName;
        this.configItemKey = builder.configItemKey;
        this.configItemValue = builder.configItemValue;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateApplicationConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configDescription
     */
    public String getConfigDescription() {
        return this.configDescription;
    }

    /**
     * @return configFileName
     */
    public String getConfigFileName() {
        return this.configFileName;
    }

    /**
     * @return configItemKey
     */
    public String getConfigItemKey() {
        return this.configItemKey;
    }

    /**
     * @return configItemValue
     */
    public String getConfigItemValue() {
        return this.configItemValue;
    }

    public static final class Builder {
        private String configDescription; 
        private String configFileName; 
        private String configItemKey; 
        private String configItemValue; 

        private Builder() {
        } 

        private Builder(UpdateApplicationConfig model) {
            this.configDescription = model.configDescription;
            this.configFileName = model.configFileName;
            this.configItemKey = model.configItemKey;
            this.configItemValue = model.configItemValue;
        } 

        /**
         * <p>The update description.</p>
         * 
         * <strong>example:</strong>
         * <p>dfs.namenode.checkpoint.period</p>
         */
        public Builder configDescription(String configDescription) {
            this.configDescription = configDescription;
            return this;
        }

        /**
         * <p>The application configuration file name.</p>
         * 
         * <strong>example:</strong>
         * <p>hdfs-site.xml</p>
         */
        public Builder configFileName(String configFileName) {
            this.configFileName = configFileName;
            return this;
        }

        /**
         * <p>The configuration item key.</p>
         * 
         * <strong>example:</strong>
         * <p>dfs.namenode.checkpoint.period</p>
         */
        public Builder configItemKey(String configItemKey) {
            this.configItemKey = configItemKey;
            return this;
        }

        /**
         * <p>The configuration item value.</p>
         * 
         * <strong>example:</strong>
         * <p>3600s</p>
         */
        public Builder configItemValue(String configItemValue) {
            this.configItemValue = configItemValue;
            return this;
        }

        public UpdateApplicationConfig build() {
            return new UpdateApplicationConfig(this);
        } 

    } 

}
