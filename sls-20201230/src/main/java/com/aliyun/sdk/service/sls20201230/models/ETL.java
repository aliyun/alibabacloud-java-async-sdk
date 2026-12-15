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
 * {@link ETL} extends {@link TeaModel}
 *
 * <p>ETL</p>
 */
public class ETL extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("configuration")
    @com.aliyun.core.annotation.Validation(required = true)
    private ETLConfiguration configuration;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("lastModifiedTime")
    private Long lastModifiedTime;

    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.NameInMap("scheduleId")
    private String scheduleId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private ETL(Builder builder) {
        this.configuration = builder.configuration;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.lastModifiedTime = builder.lastModifiedTime;
        this.name = builder.name;
        this.scheduleId = builder.scheduleId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ETL create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configuration
     */
    public ETLConfiguration getConfiguration() {
        return this.configuration;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return lastModifiedTime
     */
    public Long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return scheduleId
     */
    public String getScheduleId() {
        return this.scheduleId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private ETLConfiguration configuration; 
        private Long createTime; 
        private String description; 
        private String displayName; 
        private Long lastModifiedTime; 
        private String name; 
        private String scheduleId; 
        private String status; 

        private Builder() {
        } 

        private Builder(ETL model) {
            this.configuration = model.configuration;
            this.createTime = model.createTime;
            this.description = model.description;
            this.displayName = model.displayName;
            this.lastModifiedTime = model.lastModifiedTime;
            this.name = model.name;
            this.scheduleId = model.scheduleId;
            this.status = model.status;
        } 

        /**
         * <p>The data transformation configuration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder configuration(ETLConfiguration configuration) {
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>The time when the data transformation job was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1714274900</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>job description</p>
         * 
         * <strong>example:</strong>
         * <p>Data transformation job</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>job displayName</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>etljob</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The time when the data transformation job was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>1714274900</p>
         */
        public Builder lastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }

        /**
         * <p>job name</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>etl-20240426</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The schedule ID.</p>
         * 
         * <strong>example:</strong>
         * <p>f0eb655e501a8780808d1970ef6d04c4</p>
         */
        public Builder scheduleId(String scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        /**
         * <p>The status of the data transformation job. Valid values:</p>
         * <ol>
         * <li>RUNNING: Running.</li>
         * <li>STOPPING: Stopping.</li>
         * <li>STOPPED: Stopped.</li>
         * <li>SUCCEEDED: Succeeded.</li>
         * <li>FAILED: Failed.</li>
         * <li>STARTING: Starting.</li>
         * <li>RESTARTING: Restarting.</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public ETL build() {
            return new ETL(this);
        } 

    } 

}
