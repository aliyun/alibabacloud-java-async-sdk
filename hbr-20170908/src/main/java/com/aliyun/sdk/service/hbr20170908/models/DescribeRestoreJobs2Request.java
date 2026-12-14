// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DescribeRestoreJobs2Request} extends {@link RequestModel}
 *
 * <p>DescribeRestoreJobs2Request</p>
 */
public class DescribeRestoreJobs2Request extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Edition")
    private String edition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.List<Filters> filters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RestoreType")
    private String restoreType;

    private DescribeRestoreJobs2Request(Builder builder) {
        super(builder);
        this.edition = builder.edition;
        this.filters = builder.filters;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.restoreType = builder.restoreType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRestoreJobs2Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return filters
     */
    public java.util.List<Filters> getFilters() {
        return this.filters;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return restoreType
     */
    public String getRestoreType() {
        return this.restoreType;
    }

    public static final class Builder extends Request.Builder<DescribeRestoreJobs2Request, Builder> {
        private String edition; 
        private java.util.List<Filters> filters; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String restoreType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRestoreJobs2Request request) {
            super(request);
            this.edition = request.edition;
            this.filters = request.filters;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.restoreType = request.restoreType;
        } 

        /**
         * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        public Builder edition(String edition) {
            this.putQueryParameter("Edition", edition);
            this.edition = edition;
            return this;
        }

        /**
         * <p>The key-value pairs in the query filter.</p>
         */
        public Builder filters(java.util.List<Filters> filters) {
            this.putQueryParameter("Filters", filters);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Minimum value: 1. Maximum value: 99. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The type of the restore job. Valid values:</p>
         * <ul>
         * <li><strong>ECS_FILE</strong>: Restores data to ECS files.</li>
         * <li><strong>OSS</strong>: Restores data to Alibaba Cloud OSS.</li>
         * <li><strong>NAS</strong>: Restores data to Alibaba Cloud NAS.</li>
         * <li><strong>COMMON_FILE_SYSTEM</strong>: Restores data to Cloud Paralleled File System (CPFS) by using an agent.</li>
         * <li><strong>OTS_TABLE</strong>: Restores data to Alibaba Cloud Tablestore.</li>
         * <li><strong>UDM_ECS_ROLLBACK</strong>: Restores data to an Alibaba Cloud ECS instance.</li>
         * <li><strong>CPFS</strong>: Restores data to CPFS without using an agent.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ECS_FILE</p>
         */
        public Builder restoreType(String restoreType) {
            this.putQueryParameter("RestoreType", restoreType);
            this.restoreType = restoreType;
            return this;
        }

        @Override
        public DescribeRestoreJobs2Request build() {
            return new DescribeRestoreJobs2Request(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRestoreJobs2Request} extends {@link TeaModel}
     *
     * <p>DescribeRestoreJobs2Request</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private Filters(Builder builder) {
            this.key = builder.key;
            this.operator = builder.operator;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String key; 
            private String operator; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.key = model.key;
                this.operator = model.operator;
                this.values = model.values;
            } 

            /**
             * <p>The key in the query filter. Valid values:</p>
             * <ul>
             * <li><strong>RegionId</strong>: The region ID.</li>
             * <li><strong>PlanId</strong>: Instance ID of the backup plan.</li>
             * <li><strong>JobId</strong>: Instance ID of the backup job.</li>
             * <li><strong>VaultId</strong>: Instance ID of the backup vault.</li>
             * <li><strong>InstanceId</strong>: Instance ID of the ECS instance.</li>
             * <li><strong>Bucket</strong>: The name of the OSS bucket.</li>
             * <li><strong>FileSystemId</strong>: Instance ID of the file system.</li>
             * <li><strong>Status</strong>: The status of the job.</li>
             * <li><strong>CompleteTime</strong>: The completion time of the job.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>VaultId</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The matching operator. Default value: IN. This parameter specifies the matching operator for the key and value in the filter. Valid values:</p>
             * <ul>
             * <li><strong>EQUAL</strong>: Equal to.</li>
             * <li><strong>NOT_EQUAL</strong>: Not equal to.</li>
             * <li><strong>GREATER_THAN</strong>: Greater than.</li>
             * <li><strong>GREATER_THAN_OR_EQUAL</strong>: Greater than or equal to.</li>
             * <li><strong>LESS_THAN</strong>: Less than.</li>
             * <li><strong>LESS_THAN_OR_EQUAL</strong>: Less than or equal to.</li>
             * <li><strong>BETWEEN</strong>: Between. The value is a JSON array in the <code>[lower bound, upper bound]</code> format.</li>
             * <li><strong>IN</strong>: In. The value is an array.</li>
             * </ul>
             * <blockquote>
             * <p>When you use <strong>CompleteTime</strong> as the key, the IN operator is not supported.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>IN</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The values to match in the query filter.</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Filters build() {
                return new Filters(this);
            } 

        } 

    }
}
