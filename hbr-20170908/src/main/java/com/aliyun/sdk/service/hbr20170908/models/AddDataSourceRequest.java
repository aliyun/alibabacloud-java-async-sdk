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
 * {@link AddDataSourceRequest} extends {@link RequestModel}
 *
 * <p>AddDataSourceRequest</p>
 */
public class AddDataSourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectionInfo")
    private String connectionInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Credential")
    private String credential;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataSourceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataSourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Exclude")
    private String exclude;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Include")
    private String include;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndexLevel")
    private String indexLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Options")
    private String options;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Path")
    private java.util.List<String> path;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Schedule")
    private String schedule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SpeedLimit")
    private String speedLimit;

    private AddDataSourceRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.connectionInfo = builder.connectionInfo;
        this.credential = builder.credential;
        this.dataSourceName = builder.dataSourceName;
        this.dataSourceType = builder.dataSourceType;
        this.exclude = builder.exclude;
        this.include = builder.include;
        this.indexLevel = builder.indexLevel;
        this.options = builder.options;
        this.path = builder.path;
        this.schedule = builder.schedule;
        this.speedLimit = builder.speedLimit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddDataSourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return connectionInfo
     */
    public String getConnectionInfo() {
        return this.connectionInfo;
    }

    /**
     * @return credential
     */
    public String getCredential() {
        return this.credential;
    }

    /**
     * @return dataSourceName
     */
    public String getDataSourceName() {
        return this.dataSourceName;
    }

    /**
     * @return dataSourceType
     */
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    /**
     * @return exclude
     */
    public String getExclude() {
        return this.exclude;
    }

    /**
     * @return include
     */
    public String getInclude() {
        return this.include;
    }

    /**
     * @return indexLevel
     */
    public String getIndexLevel() {
        return this.indexLevel;
    }

    /**
     * @return options
     */
    public String getOptions() {
        return this.options;
    }

    /**
     * @return path
     */
    public java.util.List<String> getPath() {
        return this.path;
    }

    /**
     * @return schedule
     */
    public String getSchedule() {
        return this.schedule;
    }

    /**
     * @return speedLimit
     */
    public String getSpeedLimit() {
        return this.speedLimit;
    }

    public static final class Builder extends Request.Builder<AddDataSourceRequest, Builder> {
        private String clusterId; 
        private String connectionInfo; 
        private String credential; 
        private String dataSourceName; 
        private String dataSourceType; 
        private String exclude; 
        private String include; 
        private String indexLevel; 
        private String options; 
        private java.util.List<String> path; 
        private String schedule; 
        private String speedLimit; 

        private Builder() {
            super();
        } 

        private Builder(AddDataSourceRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.connectionInfo = request.connectionInfo;
            this.credential = request.credential;
            this.dataSourceName = request.dataSourceName;
            this.dataSourceType = request.dataSourceType;
            this.exclude = request.exclude;
            this.include = request.include;
            this.indexLevel = request.indexLevel;
            this.options = request.options;
            this.path = request.path;
            this.schedule = request.schedule;
            this.speedLimit = request.speedLimit;
        } 

        /**
         * <p>The ID of the client group used to access the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>cl-0004i0nlngorvgjpl7ck</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The connection information of the data source, which describes how to access the data source. Examples:</p>
         * <ul>
         * <li>On-premises NAS data source:
         * {
         *   &quot;dataServerAddresses&quot;: [
         *   {
         *       &quot;host&quot;: &quot;123.123.123.123&quot;,
         *       &quot;port&quot;: &quot;8080&quot;
         *   }
         *   ],
         *   &quot;sharePath&quot;: &quot;/share&quot;,
         *   &quot;mountOptions&quot;: &quot;vers=3&quot;,
         *   &quot;fileSystemType&quot;: &quot;nfs&quot;
         * }</li>
         * <li>CPFS for AI data source:
         * {&quot;vpcMountTarget&quot;:&quot;cpfs-010wn***wy-vpc-ta***8.cn-shanghai.cpfs.aliyuncs.com&quot;,&quot;sharePath&quot;:&quot;/&quot;}</li>
         * <li>Other large-scale file system data source:
         * {&quot;path&quot;:&quot;/mnt&quot;}</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;dataServerAddresses&quot;: [
         *         {
         *             &quot;host&quot;: &quot;123.123.123.123&quot;,
         *             &quot;port&quot;: &quot;8080&quot;
         *         }
         *     ],
         *     &quot;sharePath&quot;: &quot;/share&quot;,
         *     &quot;mountOptions&quot;: &quot;vers=3&quot;,
         *     &quot;fileSystemType&quot;: &quot;nfs&quot;
         * }</p>
         */
        public Builder connectionInfo(String connectionInfo) {
            this.putQueryParameter("ConnectionInfo", connectionInfo);
            this.connectionInfo = connectionInfo;
            return this;
        }

        /**
         * <p>The access credential for the data source. This parameter is required for on-premises NAS data sources that use the SMB protocol, OSS protocol-compatible data sources, and S3 protocol-compatible data sources. Examples:</p>
         * <ul>
         * <li>On-premises NAS data source (SMB protocol):
         * {
         *   &quot;mountUsername&quot;: &quot;*****&quot;,
         *   &quot;mountPassword&quot;: &quot;*****&quot;
         * }</li>
         * <li>OSS protocol-compatible data source or S3 protocol-compatible data source:
         * {
         *   &quot;accessKeyId&quot;: &quot;*****&quot;,
         *   &quot;accessKeySecret&quot;: &quot;*****&quot;
         * }</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;mountUsername&quot;: &quot;<em><strong><strong>&quot;,
         *     &quot;mountPassword&quot;: &quot;</strong></strong></em>&quot;
         * }</p>
         */
        public Builder credential(String credential) {
            this.putQueryParameter("Credential", credential);
            this.credential = credential;
            return this;
        }

        /**
         * <p>The name of the data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MyLocalNas</p>
         */
        public Builder dataSourceName(String dataSourceName) {
            this.putQueryParameter("DataSourceName", dataSourceName);
            this.dataSourceName = dataSourceName;
            return this;
        }

        /**
         * <p>The type of the data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>COMMON_NAS</p>
         */
        public Builder dataSourceType(String dataSourceType) {
            this.putQueryParameter("DataSourceType", dataSourceType);
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * <p>The filter that specifies the files to be excluded. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/alice/log&quot;]</p>
         */
        public Builder exclude(String exclude) {
            this.putQueryParameter("Exclude", exclude);
            this.exclude = exclude;
            return this;
        }

        /**
         * <p>The filter that specifies the files to be included. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/alice&quot;, &quot;/home/bob&quot;]</p>
         */
        public Builder include(String include) {
            this.putQueryParameter("Include", include);
            this.include = include;
            return this;
        }

        /**
         * <p>The index level. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios. Valid values:</p>
         * <ul>
         * <li>OFF: No index is created.</li>
         * <li>META: metadata index</li>
         * <li>ALL: full-text index (deprecated)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>META</p>
         */
        public Builder indexLevel(String indexLevel) {
            this.putQueryParameter("IndexLevel", indexLevel);
            this.indexLevel = indexLevel;
            return this;
        }

        /**
         * <p>The data source analysis options. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder options(String options) {
            this.putQueryParameter("Options", options);
            this.options = options;
            return this;
        }

        /**
         * <p>The list of paths for data source analysis. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
         */
        public Builder path(java.util.List<String> path) {
            this.putQueryParameter("Path", path);
            this.path = path;
            return this;
        }

        /**
         * <p>The execution cycle. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios. Format: I{startTime}{interval}. This indicates that a task is executed at an interval of {interval} starting from {startTime}. startTime: the start time, which is a UNIX timestamp in seconds. interval: an ISO 8601 time interval. For example, PT1H indicates an interval of one hour, and P1D indicates an interval of one day.</p>
         * 
         * <strong>example:</strong>
         * <p>I|1729493847|P1D</p>
         */
        public Builder schedule(String schedule) {
            this.putQueryParameter("Schedule", schedule);
            this.schedule = schedule;
            return this;
        }

        /**
         * <p>The throttling limit. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>6:21:10240</p>
         */
        public Builder speedLimit(String speedLimit) {
            this.putQueryParameter("SpeedLimit", speedLimit);
            this.speedLimit = speedLimit;
            return this;
        }

        @Override
        public AddDataSourceRequest build() {
            return new AddDataSourceRequest(this);
        } 

    } 

}
