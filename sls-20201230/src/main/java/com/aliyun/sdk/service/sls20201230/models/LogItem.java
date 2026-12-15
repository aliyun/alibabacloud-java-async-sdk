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
 * {@link LogItem} extends {@link TeaModel}
 *
 * <p>LogItem</p>
 */
public class LogItem extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Contents")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<LogContent> contents;

    @com.aliyun.core.annotation.NameInMap("Time")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer time;

    @com.aliyun.core.annotation.NameInMap("TimeNs")
    private Integer timeNs;

    private LogItem(Builder builder) {
        this.contents = builder.contents;
        this.time = builder.time;
        this.timeNs = builder.timeNs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LogItem create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return contents
     */
    public java.util.List<LogContent> getContents() {
        return this.contents;
    }

    /**
     * @return time
     */
    public Integer getTime() {
        return this.time;
    }

    /**
     * @return timeNs
     */
    public Integer getTimeNs() {
        return this.timeNs;
    }

    public static final class Builder {
        private java.util.List<LogContent> contents; 
        private Integer time; 
        private Integer timeNs; 

        private Builder() {
        } 

        private Builder(LogItem model) {
            this.contents = model.contents;
            this.time = model.time;
            this.timeNs = model.timeNs;
        } 

        /**
         * <p>The list of log fields.</p>
         * <p>This parameter is required.</p>
         */
        public Builder contents(java.util.List<LogContent> contents) {
            this.contents = contents;
            return this;
        }

        /**
         * <p>The log time in UNIX timestamp format, representing the number of seconds elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1690254376</p>
         */
        public Builder time(Integer time) {
            this.time = time;
            return this;
        }

        /**
         * <p>The nanosecond part of the log time. Valid values: 0 to 999999999.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        public Builder timeNs(Integer timeNs) {
            this.timeNs = timeNs;
            return this;
        }

        public LogItem build() {
            return new LogItem(this);
        } 

    } 

}
